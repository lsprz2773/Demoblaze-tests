package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverManager {

    private static WebDriver driver;

    public static WebDriver getDriver() {
        return driver;
    }

    public static void initDriver(String browser) {
        Logger.action("Inicializando navegador: " + browser);
        switch (browser.toLowerCase()) {
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;
            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--disable-gpu");
                options.addArguments("--no-sandbox");
                options.addArguments("--window-size=1920,1080");
                driver = new ChromeDriver(options);
                break;
        }
        driver.manage().window().maximize();
        Logger.verify("Navegador iniciado correctamente");
    }

    public static void quitDriver() {
        if (driver != null) {
            Logger.action("Cerrando navegador");
            driver.quit();
            driver = null;
            Logger.verify("Navegador cerrado");
        }
    }
}