package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.Logger;
import utils.WaitUtils;

import java.util.List;

public class HomePage {

    private final WebDriver driver;
    private static final String URL = "https://www.demoblaze.com/";

    private final By productCards   = By.cssSelector(".card-title a");
    private final By cartNavLink    = By.id("cartur");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        Logger.action("Abriendo pagina: " + URL);
        driver.get(URL);
        WaitUtils.waitForElement(driver, productCards);
        Logger.verify("Pagina principal cargada correctamente");
    }

    public void clickOnProduct(String productName) {
        Logger.action("Buscando producto en la lista: " + productName);
        WaitUtils.hardWait(1500);
        List<WebElement> products = driver.findElements(productCards);
        for (WebElement product : products) {
            if (product.getText().equalsIgnoreCase(productName)) {
                product.click();
                Logger.verify("Producto seleccionado: " + productName);
                return;
            }
        }
        throw new RuntimeException("Producto no encontrado: " + productName);
    }

    public void goToCart() {
        Logger.action("Navegando al carrito");
        WaitUtils.waitForClickable(driver, cartNavLink).click();
        Logger.verify("Vista del carrito abierta");
    }
}