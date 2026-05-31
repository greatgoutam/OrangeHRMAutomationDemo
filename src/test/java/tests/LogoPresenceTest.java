package tests;

import core.BaseTest;
import core.DriverManager;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import reporting.ExtentTestManager;

public class LogoPresenceTest extends BaseTest {

  @Test(description = "Verify OrangeHRM logo is present in the left corner")
  public void verifyOrangeHrmLogoIsPresent() {
    HomePage home = new HomePage(DriverManager.get());
    ExtentTestManager.get().info("Checking OrangeHRM logo visibility in header");
    Assert.assertTrue(home.isLogoDisplayedInLeftCorner(), "OrangeHRM logo should be visible");
  }
}
