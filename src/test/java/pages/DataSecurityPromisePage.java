package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DataSecurityPromisePage extends BasePage {
  private static final String RACKSPACE_TEXT = "Cloud Service Provider";

  public DataSecurityPromisePage(WebDriver driver) {
    super(driver);
    dismissPopupsIfPresent();
    waits.visible(By.xpath("//h2[contains(.,'RACKSPACE') or contains(.,'Rackspace')]"));
  }

  public boolean isRackspaceProviderTextVisible() {
    WebElement heading =
        waits.visible(
            By.xpath(
                "//*[self::h1 or self::h2 or self::h3][contains(normalize-space(),'"
                    + RACKSPACE_TEXT
                    + "') and contains(.,'RACKSPACE')]"));
    return heading.isDisplayed();
  }

  public String getRackspaceProviderText() {
    WebElement heading =
        waits.visible(
            By.xpath(
                "//*[self::h1 or self::h2 or self::h3][contains(normalize-space(),'"
                    + RACKSPACE_TEXT
                    + "') and contains(.,'RACKSPACE')]"));
    return heading.getText().trim();
  }
}
