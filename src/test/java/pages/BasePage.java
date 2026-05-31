package pages;

import core.Waits;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public abstract class BasePage {
  protected final WebDriver driver;
  protected final Waits waits;

  protected BasePage(WebDriver driver) {
    this.driver = driver;
    this.waits = new Waits(driver);
    PageFactory.initElements(driver, this);
  }

  protected void dismissPopupsIfPresent() {
    List<WebElement> closeButtons =
        driver.findElements(By.cssSelector("button.close, .modal-close, [aria-label='Close']"));
    for (WebElement btn : closeButtons) {
      if (btn.isDisplayed()) {
        try {
          btn.click();
        } catch (Exception ignored) {
          // Popup may disappear between find and click.
        }
      }
    }
  }
}
