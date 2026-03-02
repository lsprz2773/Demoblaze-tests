package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.Logger;
import utils.WaitUtils;

import java.util.List;
import java.util.stream.Collectors;

public class CartPage {

    private final WebDriver driver;

    private final By cartItems    = By.cssSelector("#tbodyid tr");
    private final By productNames = By.cssSelector("#tbodyid tr td:nth-child(2)");
    private final By deleteButtons = By.xpath("//a[contains(text(),'Delete')]");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public void waitForCartToLoad() {
        Logger.action("Esperando carga del carrito...");
        WaitUtils.hardWait(2000);
        Logger.verify("Carrito cargado");
    }

    public List<String> getProductNamesInCart() {
        waitForCartToLoad();
        List<WebElement> elements = driver.findElements(productNames);
        List<String> names = elements.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
        Logger.info("Productos encontrados en carrito: " + names);
        return names;
    }

    public int getCartItemCount() {
        int count = driver.findElements(cartItems).size();
        Logger.info("Cantidad de items en carrito: " + count);
        return count;
    }

    public boolean isProductInCart(String productName) {
        Logger.action("Verificando si '" + productName + "' esta en el carrito");
        List<String> names = getProductNamesInCart();
        boolean found = names.stream().anyMatch(name -> name.equalsIgnoreCase(productName));
        if (found) {
            Logger.verify("Producto '" + productName + "' encontrado en el carrito");
        } else {
            Logger.info("Producto '" + productName + "' NO encontrado en el carrito");
        }
        return found;
    }

    public void deleteProduct(String productName) {
        waitForCartToLoad();
        Logger.action("Eliminando producto del carrito: " + productName);
        List<WebElement> rows = driver.findElements(cartItems);
        for (WebElement row : rows) {
            WebElement nameCell = row.findElement(By.cssSelector("td:nth-child(2)"));
            if (nameCell.getText().equalsIgnoreCase(productName)) {
                row.findElement(By.xpath(".//a[contains(text(),'Delete')]")).click();
                WaitUtils.hardWait(1500);
                Logger.verify("Producto eliminado: " + productName);
                return;
            }
        }
        throw new RuntimeException("Producto no encontrado en carrito: " + productName);
    }
}