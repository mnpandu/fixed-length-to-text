package com.test.fixedwidth;

import java.util.*;

/** Immutable record layout + renderer for fixed-width lines. */
public record Layout(List<Field> fields, int totalWidth, Overflow overflow) {

    /** Build from {name → 1-based start} positions; lengths derived from next start / totalWidth. */
    public static Layout fromPositions(
            Map<String,Integer> starts, int totalWidth, Overflow overflow,
            Map<String,FieldOption> perField, Defaults defaults) {

        Objects.requireNonNull(starts, "starts");
        if (starts.isEmpty()) throw new IllegalArgumentException("positions map is empty");

        var sorted = starts.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .toList();

        List<Field> fs = new ArrayList<>(sorted.size());
        for (int i = 0; i < sorted.size(); i++) {
            String name = sorted.get(i).getKey();
            int start = sorted.get(i).getValue();
            int endEx = (i + 1 < sorted.size()) ? sorted.get(i + 1).getValue() : totalWidth + 1;
            int len = endEx - start;
            if (len <= 0) throw new IllegalArgumentException("Non-positive length for field: " + name);
            fs.add(Field.of(name, start, len, defaults, perField == null ? null : perField.get(name)));
        }
        validate(fs, totalWidth);
        return new Layout(List.copyOf(fs), totalWidth, overflow);
    }

    /** Build from {name → [start,end]} (inclusive) — ideal for Excel Start/End specs or DB rows. */
    public static Layout fromStartEnd(
            Map<String,int[]> startEndInclusive, int totalWidth, Overflow overflow,
            Map<String,FieldOption> perField, Defaults defaults) {

        Objects.requireNonNull(startEndInclusive, "startEndInclusive");
        if (startEndInclusive.isEmpty()) throw new IllegalArgumentException("start/end map is empty");

        var sorted = startEndInclusive.entrySet().stream()
                .sorted(Comparator.comparingInt(e -> e.getValue()[0]))
                .toList();

        List<Field> fs = new ArrayList<>(sorted.size());
        for (var e : sorted) {
            String name = e.getKey();
            int start1 = e.getValue()[0];
            int end1   = e.getValue()[1];
            int len    = end1 - start1 + 1;
            if (len <= 0) throw new IllegalArgumentException("Non-positive length for field: " + name);
            fs.add(Field.of(name, start1, len, defaults, perField == null ? null : perField.get(name)));
        }
        validate(fs, totalWidth);
        return new Layout(List.copyOf(fs), totalWidth, overflow);
    }

    private static void validate(List<Field> fs, int totalWidth) {
        fs.sort(Comparator.comparingInt(Field::start1));
        for (int i = 0; i < fs.size() - 1; i++)
            if (fs.get(i + 1).start1() <= fs.get(i).end1())
                throw new IllegalArgumentException("Overlap: " + fs.get(i).name() + " & " + fs.get(i + 1).name());
        if (fs.get(fs.size() - 1).end1() != totalWidth)
            throw new IllegalArgumentException("Last field ends at " + fs.get(fs.size() - 1).end1()
                    + ", totalWidth=" + totalWidth);
    }

    /** Render one fixed-width line from field-name → value. */
    public String render(Map<String,String> values) {
        char[] buf = new char[totalWidth];
        Arrays.fill(buf, ' ');
        for (Field f : fields) {
            if (f.filler()) {
                Arrays.fill(buf, f.start0(), f.start0() + f.length(), f.pad());
                continue;
            }
            String v = values.get(f.name());
            if ((v == null || v.isEmpty()) && f.defaultValue() != null) v = f.defaultValue();
            if ((v == null || v.isEmpty()) && f.required())
                throw new IllegalArgumentException("Missing required field: " + f.name());
            v = (v == null) ? "" : v;

            String out = fit(v, f.length(), f.align(), f.pad(), overflow);
            out.getChars(0, f.length(), buf, f.start0());
        }
        return new String(buf);
    }

    private static String fit(String v, int len, Align align, char pad, Overflow overflow) {
        if (v.length() == len) return v;
        if (v.length() > len) {
            if (overflow == Overflow.TRUNCATE) return v.substring(0, len);
            throw new IllegalArgumentException("Value '" + v + "' exceeds length " + len);
        }
        int pads = len - v.length();
        return (align == Align.RIGHT)
                ? String.valueOf(pad).repeat(pads) + v
                : v + String.valueOf(pad).repeat(pads);
    }
}