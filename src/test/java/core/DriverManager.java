package core;

import org.openqa.selenium.WebDriver;

public final class DriverManager {
  private static final ThreadLocal<WebDriver> TL = new ThreadLocal<>();

  private DriverManager() {}

  public static void set(WebDriver driver) {
    TL.set(driver);
  }

  public static WebDriver get() {
    WebDriver driver = TL.get();
    if (driver == null) {
      throw new IllegalStateException("WebDriver is not set for this thread.");
    }
    return driver;
  }

  public static void quit() {
    WebDriver driver = TL.get();
    try {
      if (driver != null) driver.quit();
    } finally {
      TL.remove();
    }
  }
}
