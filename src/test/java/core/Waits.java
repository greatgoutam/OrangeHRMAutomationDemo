package core;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class Waits {
  private final WebDriverWait wait;

  public Waits(WebDriver driver) {
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(Config.explicitWaitSeconds()));
  }

  public WebElement visible(By locator) {
    return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
  }

  public WebElement clickable(By locator) {
    return wait.until(ExpectedConditions.elementToBeClickable(locator));
  }

  public boolean isVisible(By locator) {
    return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
  }
}
