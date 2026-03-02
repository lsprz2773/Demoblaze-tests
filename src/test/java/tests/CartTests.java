package tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.HomePage;
import pages.ProductPage;
import utils.BaseTest;
import utils.DriverManager;
import utils.Logger;

import java.util.List;

public class CartTests extends BaseTest {

    private static final String PRODUCT_1 = "Samsung galaxy s6";
    private static final String PRODUCT_2 = "Nokia lumia 1520";

    // TC-CART-01
    @Test(description = "TC-CART-01: Agregar producto, validar alerta y presencia en carrito")
    public void TC_CART_01_addProductToCart() {
        Logger.testStart("TC-CART-01", "Agregar producto, validar alerta y presencia en carrito");

        WebDriver driver    = DriverManager.getDriver();
        HomePage homePage   = new HomePage(driver);
        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage   = new CartPage(driver);

        homePage.open();
        homePage.clickOnProduct(PRODUCT_1);

        productPage.addToCart();
        String alertMsg = productPage.acceptAlertAndGetMessage();

        Logger.action("Validando mensaje de alerta");
        Assert.assertNotNull(alertMsg, "La alerta no deberia ser nula");
        Assert.assertTrue(
            alertMsg.toLowerCase().contains("product added"),
            "La alerta deberia confirmar que el producto fue agregado. Mensaje: " + alertMsg
        );
        Logger.verify("Mensaje de alerta valido: \"" + alertMsg + "\"");

        homePage.goToCart();

        Logger.action("Validando presencia de '" + PRODUCT_1 + "' en el carrito");
        Assert.assertTrue(
            cartPage.isProductInCart(PRODUCT_1),
            "El producto '" + PRODUCT_1 + "' deberia estar en el carrito"
        );

        Logger.testPass("TC-CART-01");
    }

    // TC-CART-02
    @Test(description = "TC-CART-02: Agregar dos productos distintos y validar ambos en el carrito")
    public void TC_CART_02_addMultipleProductsToCart() {
        Logger.testStart("TC-CART-02", "Agregar dos productos distintos y validar ambos en el carrito");

        WebDriver driver    = DriverManager.getDriver();
        HomePage homePage   = new HomePage(driver);
        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage   = new CartPage(driver);

        homePage.open();
        homePage.clickOnProduct(PRODUCT_1);
        productPage.addToCart();
        productPage.acceptAlertAndGetMessage();

        homePage.open();
        homePage.clickOnProduct(PRODUCT_2);
        productPage.addToCart();
        productPage.acceptAlertAndGetMessage();

        homePage.goToCart();
        List<String> cartProducts = cartPage.getProductNamesInCart();

        Logger.action("Validando que '" + PRODUCT_1 + "' esta en el carrito");
        Assert.assertTrue(
            cartPage.isProductInCart(PRODUCT_1),
            "El carrito deberia contener: " + PRODUCT_1 + ". Contenido actual: " + cartProducts
        );

        Logger.action("Validando que '" + PRODUCT_2 + "' esta en el carrito");
        Assert.assertTrue(
            cartPage.isProductInCart(PRODUCT_2),
            "El carrito deberia contener: " + PRODUCT_2 + ". Contenido actual: " + cartProducts
        );

        Logger.action("Validando cantidad total de productos en carrito");
        Assert.assertEquals(cartPage.getCartItemCount(), 2,
            "El carrito deberia tener exactamente 2 productos");
        Logger.verify("Cantidad de productos correcta: 2");

        Logger.testPass("TC-CART-02");
    }

    // TC-CART-03
    @Test(description = "TC-CART-03: Eliminar un producto del carrito y validar que desaparece")
    public void TC_CART_03_deleteProductFromCart() {
        Logger.testStart("TC-CART-03", "Eliminar un producto del carrito y validar que desaparece");

        WebDriver driver    = DriverManager.getDriver();
        HomePage homePage   = new HomePage(driver);
        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage   = new CartPage(driver);

        homePage.open();
        homePage.clickOnProduct(PRODUCT_1);
        productPage.addToCart();
        productPage.acceptAlertAndGetMessage();

        homePage.goToCart();

        Logger.action("Verificando pre-condicion: producto debe estar en carrito");
        Assert.assertTrue(
            cartPage.isProductInCart(PRODUCT_1),
            "Pre-condicion fallida: el producto deberia estar en el carrito antes de eliminarlo"
        );

        cartPage.deleteProduct(PRODUCT_1);

        Logger.action("Validando que '" + PRODUCT_1 + "' ya no esta en el carrito");
        Assert.assertFalse(
            cartPage.isProductInCart(PRODUCT_1),
            "El producto '" + PRODUCT_1 + "' deberia haber sido eliminado del carrito"
        );

        Logger.action("Validando que el carrito esta vacio");
        Assert.assertEquals(cartPage.getCartItemCount(), 0,
            "El carrito deberia estar vacio tras eliminar el producto");
        Logger.verify("Carrito vacio confirmado");

        Logger.testPass("TC-CART-03");
    }

    
    // TC-CART-04
    @Test(description = "TC-CART-04: Validar que el carrito persiste despues de refrescar la pagina")
    public void TC_CART_04_cartPersistenceAfterRefresh() {
        Logger.testStart("TC-CART-04", "Validar que el carrito persiste despues de refrescar la pagina");

        WebDriver driver    = DriverManager.getDriver();
        HomePage homePage   = new HomePage(driver);
        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage   = new CartPage(driver);

        homePage.open();
        homePage.clickOnProduct(PRODUCT_1);
        productPage.addToCart();
        productPage.acceptAlertAndGetMessage();

        homePage.goToCart();

        Logger.action("Verificando pre-condicion: producto debe estar en carrito antes del refresh");
        Assert.assertTrue(
            cartPage.isProductInCart(PRODUCT_1),
            "Pre-condicion fallida: el producto deberia estar en el carrito antes del refresh"
        );

        Logger.action("Refrescando la pagina del carrito");
        driver.navigate().refresh();
        Logger.verify("Pagina refrescada");

        Logger.action("Validando que '" + PRODUCT_1 + "' sigue en el carrito tras el refresh");
        Assert.assertTrue(
            cartPage.isProductInCart(PRODUCT_1),
            "El producto '" + PRODUCT_1 + "' deberia persistir en el carrito tras refrescar"
        );

        Logger.testPass("TC-CART-04");
    }
}