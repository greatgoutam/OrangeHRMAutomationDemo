package tests;

import core.BaseTest;
import core.DriverManager;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DataSecurityPromisePage;
import pages.HomePage;
import reporting.ExtentTestManager;
import utils.ScreenshotUtil;

public class DataSecurityPromiseTest extends BaseTest {

  @Test(description = "Verify Rackspace text and capture screenshot")
  public void verifyDataSecurityPromiseRackspaceText() {
    HomePage home = new HomePage(DriverManager.get());
    ExtentTestManager.get().info("Hover on Resources and click Data Security Promise");
    DataSecurityPromisePage page = home.hoverResourcesAndOpenDataSecurityPromise();

    String text = page.getRackspaceProviderText();
    ExtentTestManager.get().info("Found text: " + text);

    Assert.assertTrue(
        page.isRackspaceProviderTextVisible(),
        "Cloud Service Provider - RACKSPACE text should be visible");
    Assert.assertTrue(
        text.contains("Cloud Service Provider") && text.toUpperCase().contains("RACKSPACE"),
        "Text should mention Cloud Service Provider and RACKSPACE");

    String screenshotPath = ScreenshotUtil.capture("data_security_promise_rackspace");
    ExtentTestManager.get().info("Screenshot saved: " + screenshotPath);
  }
}
