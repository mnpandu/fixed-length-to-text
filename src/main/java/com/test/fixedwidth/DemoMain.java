package com.test.fixedwidth;



import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class DemoMain {
    public static void main(String[] args) throws Exception {
        InMemoryLayoutRepo repo = new InMemoryLayoutRepo();

        Layout header = LayoutBuilder.fromPojoList(repo.loadHeaderLayout(), 80); // adjust to 131/188 if needed
        Layout claim  = LayoutBuilder.fromPojoList(repo.loadClaimLayout(),   10);
        Layout line   = LayoutBuilder.fromPojoList(repo.loadClaimLineLayout(), 5);

        Map<String,String> headerVals = Map.of(
            "File Type", "CLAIM",
            "File Format Version", "004",
            "Record Count", "000002",
            "Record Length", "0188",
            "Create Date", "20250804",
            "Source System", "09101",
            "Review Category", "N"
        );
        Map<String,String> claimVals = Map.of(
            "Record Type", "C",
            "Source Organization", "33701",
            "MAC Jurisdiction", "910",
            "Claim Type","1"
        );
        List<Map<String,String>> lineVals = List.of(
            Map.of("Record Type","P","Line-item number","6","Diag Code","C"),
            Map.of("Record Type","P","Line-item number","7","Diag Code","C")
        );

        List<String> out = new ArrayList<>();
        out.add(header.render(headerVals));  // line 1: header
        out.add(claim.render(claimVals));    // line 2: claim
        lineVals.forEach(v -> out.add(line.render(v))); // lines 3..n: claim lines

        Path file = Path.of("claims_out.txt");
        Files.write(file, out, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);

        System.out.println("Wrote " + file.toAbsolutePath());
        out.forEach(System.out::println);
    }
}
