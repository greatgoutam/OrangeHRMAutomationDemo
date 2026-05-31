package core;

import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public final class DriverFactory {
  private DriverFactory() {}

  public static WebDriver createDriver() {
    String browser = Config.browser().toLowerCase();
    if (!"chrome".equals(browser)) {
      throw new IllegalArgumentException("Only chrome is configured. Found: " + browser);
    }

    WebDriverManager.chromedriver().setup();
    ChromeOptions options = new ChromeOptions();
    if (Config.headless()) {
      options.addArguments("--headless=new");
    }
    options.addArguments("--window-size=1366,768");
    options.addArguments("--disable-notifications");

    WebDriver driver = new ChromeDriver(options);
    driver.manage().timeouts().implicitlyWait(Duration.ZERO);
    driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
    driver.manage().window().maximize();
    return driver;
  }
}
