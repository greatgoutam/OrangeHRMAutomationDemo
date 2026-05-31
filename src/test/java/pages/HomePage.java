package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

  @FindBy(css = "a.navbar-brand img, img[alt*='OrangeHRM'], a[href='https://orangehrm.com/'] img")
  private WebElement orangeHrmLogo;

  @FindBy(xpath = "//nav//a[contains(normalize-space(),'Resources')]")
  private WebElement resourcesMenu;

  @FindBy(xpath = "//a[contains(normalize-space(),'Data Security Promise')]")
  private WebElement dataSecurityPromiseLink;

  public HomePage(WebDriver driver) {
    super(driver);
    dismissPopupsIfPresent();
  }

  public boolean isLogoDisplayedInLeftCorner() {
    waits.visible(
        org.openqa.selenium.By.cssSelector(
            "a.navbar-brand img, img[alt*='OrangeHRM'], a[href='https://orangehrm.com/'] img"));
    return orangeHrmLogo.isDisplayed();
  }

  public DataSecurityPromisePage hoverResourcesAndOpenDataSecurityPromise() {
    Actions actions = new Actions(driver);
    actions.moveToElement(resourcesMenu).perform();
    waits.clickable(org.openqa.selenium.By.xpath("//a[contains(normalize-space(),'Data Security Promise')]"));
    dataSecurityPromiseLink.click();
    return new DataSecurityPromisePage(driver);
  }
}
