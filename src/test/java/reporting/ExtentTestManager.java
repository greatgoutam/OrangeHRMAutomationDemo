package reporting;

import com.aventstack.extentreports.ExtentTest;

public final class ExtentTestManager {
  private static final ThreadLocal<ExtentTest> TL = new ThreadLocal<>();

  private ExtentTestManager() {}

  public static void set(ExtentTest test) {
    TL.set(test);
  }

  public static ExtentTest get() {
    ExtentTest t = TL.get();
    if (t == null) throw new IllegalStateException("ExtentTest is not set for this thread.");
    return t;
  }

  public static void remove() {
    TL.remove();
  }
}
