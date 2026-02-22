package framework.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
// ...existing imports...

public class ExtentReportManager {
    private static ExtentReports extent;

    public static synchronized ExtentReports getExtentReports() {
        if (extent == null) {
            // ...existing code...
            extent = new ExtentReports();
            // configure reporter as needed
        }
        return extent;
    }
}
