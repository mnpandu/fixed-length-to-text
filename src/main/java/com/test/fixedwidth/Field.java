package com.test.fixedwidth;


import java.util.Locale;

/** Immutable field spec with derived length. */
public record Field(
        String name, int start1, int length,
        char pad, Align align, boolean required, String defaultValue, boolean filler
) {
    int start0() { return start1 - 1; }
    int end1()   { return start1 + length - 1; }

    static Field of(String name, int start1, int length, Defaults d, FieldOption opt) {
        boolean filler = name.toUpperCase(Locale.ROOT).startsWith("FILLER");
        Align align = filler ? Align.LEFT : (opt != null && opt.align() != null ? opt.align() : d.align());
        char pad = filler ? ' ' : (opt != null && opt.pad() != null ? opt.pad() : d.pad());
        boolean required = !filler && (opt != null && opt.required() != null ? opt.required() : d.required());
        String defVal = filler ? null : (opt != null ? opt.defaultValue() : d.defaultValue());
        return new Field(name, start1, length, pad, align, required, defVal, filler);
    }
}
