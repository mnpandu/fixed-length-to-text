package com.test.fixedwidth;


import java.util.List;

public class InMemoryLayoutRepo {

    // Header layout
    public List<FieldSpecPojo> loadHeaderLayout() {
        return List.of(
            new FieldSpecPojo("File Type", 1, 10, "LEFT", ' ', true, null, false, 1),
            new FieldSpecPojo("FILLER_1", 11, 11, "LEFT", ' ', false, null, true, 2),
            new FieldSpecPojo("File Format Version", 12, 14, "RIGHT", '0', true, null, false, 3),
            new FieldSpecPojo("Record Count", 16, 21, "RIGHT", '0', true, null, false, 5),
            new FieldSpecPojo("Record Length", 23, 26, "RIGHT", '0', true, null, false, 7),
            new FieldSpecPojo("Create Date", 28, 35, "RIGHT", '0', true, null, false, 9),
            new FieldSpecPojo("Source System", 43, 47, "LEFT", ' ', true, null, false, 11),
            new FieldSpecPojo("Review Category", 49, 50, "LEFT", ' ', true, null, false, 13),
            new FieldSpecPojo("FILLER_7", 51, 80, "LEFT", ' ', false, null, true, 14)
        );
    }

    // Claim layout
    public List<FieldSpecPojo> loadClaimLayout() {
        return List.of(
            new FieldSpecPojo("Record Type", 1, 1, "LEFT", ' ', true, null, false, 1),
            new FieldSpecPojo("Source Organization", 2, 6, "RIGHT", '0', true, null, false, 2),
            new FieldSpecPojo("MAC Jurisdiction", 7, 9, "RIGHT", '0', true, null, false, 3),
            new FieldSpecPojo("Claim Type", 10, 10, "RIGHT", '0', true, null, false, 4)
        );
    }

    // Claim line layout
    public List<FieldSpecPojo> loadClaimLineLayout() {
        return List.of(
            new FieldSpecPojo("Record Type", 1, 1, "LEFT", ' ', true, null, false, 1),
            new FieldSpecPojo("Line-item number", 2, 4, "RIGHT", '0', true, null, false, 2),
            new FieldSpecPojo("Diag Code", 5, 5, "LEFT", ' ', true, null, false, 3)
        );
    }
}
