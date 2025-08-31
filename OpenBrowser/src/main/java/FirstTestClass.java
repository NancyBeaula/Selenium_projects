import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;


public class FirstTestClass
{
    WebDriver driver;
    WebDriverWait wait;



    @BeforeMethod
    void setup()
    {
        ChromeOptions options = new ChromeOptions();

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");
    }


    @Test(priority = 1)
    void loginStandardUser()
    {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        String title = driver.getTitle();
        System.out.println("The title is " + title);
        Assert.assertNotNull(title);
        Assert.assertTrue(title.contains("Swag Labs"));
        WebElement username = driver.findElement(By.id("user-name"));
        WebElement password = driver.findElement(By.id("password"));

        /* Standard User*/
        username.sendKeys("standard_user");
        password.sendKeys("secret_sauce");

        WebElement loginButton = driver.findElement(By.id("login-button"));
        loginButton.click();

        try
        {
            Thread.sleep(4000);
        }
        catch (Exception e)
        {
            System.out.println(e.getMessage());
        }

        /*Clicking the product*/
        wait.until(ExpectedConditions.urlContains("inventory.html"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".inventory_list")));
        WebElement clickProduct = driver.findElement(By.id("item_4_title_link"));
        clickProduct.click();

        /*Clicking Add to Cart*/
        WebElement addToCart = driver.findElement(By.id("add-to-cart"));
        addToCart.click();

        /*Clicking shopping cart on top*/
        WebElement shoppingCart = driver.findElement(By.id("shopping_cart_container"));
        shoppingCart.click();

        /*Clicking checkout*/
        WebElement checkOut = driver.findElement(By.id("checkout"));
        checkOut.click();

        /*Filling Information*/
        WebElement firstName = driver.findElement(By.id("first-name"));
        WebElement lastName = driver.findElement(By.id("last-name"));
        WebElement postalCode = driver.findElement(By.id("postal-code"));

        firstName.sendKeys("Nancy");
        lastName.sendKeys("Beaula");
        postalCode.sendKeys("N2L3X1");

        WebElement cont = driver.findElement(By.id("continue"));
        cont.click();

        /*Finishing checkout*/
        WebElement finish = driver.findElement(By.name("finish"));
        finish.click();

        /*Verifying if added */
        Assert.assertEquals(By.cssSelector("[data-test='complete-header']").findElement(driver).getText().replaceAll("\\s+"," ").trim(),
                "Thank you for your order!"

        );


    }
    @AfterClass(alwaysRun = true)
    void teardown()
    {
        if(driver !=null)
            driver.quit();
    }
}


