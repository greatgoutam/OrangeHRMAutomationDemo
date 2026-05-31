package reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ExtentManager {
  private static ExtentReports extent;

  private ExtentManager() {}

  public static synchronized ExtentReports getExtent() {
    if (extent != null) return extent;

    String ts = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
    Path reportsDir = Path.of("test-output", "extent");
    try {
      Files.createDirectories(reportsDir);
    } catch (Exception e) {
      throw new RuntimeException("Failed to create report directory: " + reportsDir, e);
    }

    Path reportPath = reportsDir.resolve("ExtentReport_" + ts + ".html");
    ExtentSparkReporter spark = new ExtentSparkReporter(reportPath.toString());
    spark.config().setReportName("OrangeHRM UI Automation");
    spark.config().setDocumentTitle("Hybrid Framework Report");

    extent = new ExtentReports();
    extent.attachReporter(spark);
    extent.setSystemInfo("Browser", System.getProperty("browser", "chrome"));
    extent.setSystemInfo("Base URL", System.getProperty("baseUrl", "https://orangehrm.com/"));
    return extent;
  }
}
