package core;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import reporting.ExtentManager;
import reporting.ExtentTestManager;

public abstract class BaseTest {
  private static ExtentReports extent;

  @BeforeSuite(alwaysRun = true)
  public void beforeSuite() {
    extent = ExtentManager.getExtent();
  }

  @Parameters({"baseUrl", "browser", "headless"})
  @BeforeMethod(alwaysRun = true)
  public void setup(
      @Optional String baseUrl,
      @Optional String browser,
      @Optional String headless,
      org.testng.ITestContext ctx,
      java.lang.reflect.Method method) {

    if (baseUrl != null && !baseUrl.isBlank()) System.setProperty("baseUrl", baseUrl);
    if (browser != null && !browser.isBlank()) System.setProperty("browser", browser);
    if (headless != null && !headless.isBlank()) System.setProperty("headless", headless);

    DriverManager.set(DriverFactory.createDriver());
    DriverManager.get().get(Config.baseUrl());

    String testName = method.getName();
    ExtentTest test = extent.createTest(ctx.getName() + " - " + testName);
    ExtentTestManager.set(test);
    test.info("Navigated to: " + Config.baseUrl());
  }

  @AfterMethod(alwaysRun = true)
  public void teardown(ITestResult result) {
    try {
      ExtentTest t = ExtentTestManager.get();
      switch (result.getStatus()) {
        case ITestResult.SUCCESS -> t.pass("Test passed");
        case ITestResult.FAILURE -> t.fail(result.getThrowable());
        case ITestResult.SKIP -> t.skip(result.getThrowable());
        default -> t.warning("Test finished with status: " + result.getStatus());
      }
    } finally {
      ExtentTestManager.remove();
      DriverManager.quit();
    }
  }

  @AfterSuite(alwaysRun = true)
  public void afterSuite() {
    if (extent != null) extent.flush();
  }
}
