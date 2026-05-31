package core;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class Config {
  private static final Properties PROPS = new Properties();
  private static volatile boolean loaded = false;

  private Config() {}

  private static void loadIfNeeded() {
    if (loaded) return;
    synchronized (Config.class) {
      if (loaded) return;
      try (InputStream is = Config.class.getClassLoader().getResourceAsStream("config.properties")) {
        if (is != null) {
          PROPS.load(is);
        }
      } catch (IOException e) {
        throw new RuntimeException("Failed to load config.properties", e);
      }
      loaded = true;
    }
  }

  private static String fromSysPropOrFile(String key, String defaultValue) {
    String sys = System.getProperty(key);
    if (sys != null && !sys.isBlank()) return sys.trim();
    loadIfNeeded();
    String val = PROPS.getProperty(key);
    if (val != null && !val.isBlank()) return val.trim();
    return defaultValue;
  }

  public static String baseUrl() {
    return fromSysPropOrFile("baseUrl", "https://orangehrm.com/");
  }

  public static String browser() {
    return fromSysPropOrFile("browser", "chrome");
  }

  public static boolean headless() {
    return Boolean.parseBoolean(fromSysPropOrFile("headless", "false"));
  }

  public static int explicitWaitSeconds() {
    return Integer.parseInt(fromSysPropOrFile("explicitWaitSeconds", "15"));
  }
}
