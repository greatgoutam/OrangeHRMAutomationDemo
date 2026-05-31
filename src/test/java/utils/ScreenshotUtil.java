package utils;

import com.aventstack.extentreports.ExtentTest;
import core.DriverManager;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import reporting.ExtentTestManager;

public final class ScreenshotUtil {
  private ScreenshotUtil() {}

  public static String capture(String name) {
    WebDriver driver = DriverManager.get();
    Path dir = Path.of("test-output", "screenshots");
    try {
      Files.createDirectories(dir);
    } catch (IOException e) {
      throw new RuntimeException("Failed to create screenshot directory", e);
    }

    String ts = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
    String fileName = name + "_" + ts + ".png";
    Path filePath = dir.resolve(fileName);

    byte[] bytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    try {
      Files.write(filePath, bytes);
    } catch (IOException e) {
      throw new RuntimeException("Failed to save screenshot", e);
    }

    ExtentTest test = ExtentTestManager.get();
    test.addScreenCaptureFromPath(filePath.toString(), name);
    return filePath.toString();
  }
}
