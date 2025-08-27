package com.test.fixedwidth;



import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class LayoutBuilder {
    public static Layout fromPojoList(List<FieldSpecPojo> pojos, int totalWidth) {
        Map<String,int[]> startEnd = new LinkedHashMap<>();
        Map<String,FieldOption> opts = new HashMap<>();

        // keep declared order (ordinal then start_pos if desired)
        pojos.stream()
             .sorted(Comparator.comparingInt(FieldSpecPojo::getOrdinal)
                               .thenComparingInt(FieldSpecPojo::getStartPos))
             .forEach(p -> {
                 startEnd.put(p.getName(), new int[]{p.getStartPos(), p.getEndPos()});
                 if (!p.isFiller()) {
                     Align a = "RIGHT".equalsIgnoreCase(p.getAlign()) ? Align.RIGHT : Align.LEFT;
                     opts.put(p.getName(), FieldOption.of(a, p.getPadChar(), p.isRequired(), p.getDefaultValue()));
                 }
             });

        return Layout.fromStartEnd(startEnd, totalWidth, Overflow.ERROR, opts, Defaults.standard());
    }
}
