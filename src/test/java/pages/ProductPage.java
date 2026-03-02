package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.Logger;
import utils.WaitUtils;

public class ProductPage {

    private final WebDriver driver;

    private final By addToCartBtn = By.xpath("//a[contains(text(),'Add to cart')]");
    private final By productTitle = By.cssSelector(".name");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getProductTitle() {
        return WaitUtils.waitForElement(driver, productTitle).getText();
    }

    public void addToCart() {
        String title = WaitUtils.waitForElement(driver, productTitle).getText();
        Logger.action("Haciendo clic en 'Add to cart' para: " + title);
        WaitUtils.waitForClickable(driver, addToCartBtn).click();
        WaitUtils.waitForAlert(driver);
        Logger.verify("Alerta de confirmacion detectada");
    }

    public String acceptAlertAndGetMessage() {
        WaitUtils.waitForAlert(driver);
        String message = driver.switchTo().alert().getText();
        Logger.info("Mensaje de alerta: \"" + message + "\"");
        driver.switchTo().alert().accept();
        Logger.verify("Alerta aceptada exitosamente");
        return message;
    }
}