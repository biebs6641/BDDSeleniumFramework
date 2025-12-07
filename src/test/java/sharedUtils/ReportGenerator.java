package sharedUtils;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;
import java.io.File;
import java.util.*;

public class ReportGenerator {

    public static void generateReport() {
        File reportOutputDir = new File("target/CustomReport");
        List<String> jsonFiles = new ArrayList<>();
        jsonFiles.add("target/result.json");

        Configuration config = new Configuration(reportOutputDir, "Cucumber Report");
        config.setBuildNumber("1.0");
        
        ReportBuilder reportBuilder = new ReportBuilder(jsonFiles, config);
        reportBuilder.generateReports();
    }
}

