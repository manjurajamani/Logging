package Logging;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Logging_Test {

    private static final Logger log = Logger.getLogger(Logging_Test.class.getName());


    @Test

    public void testValidLogin(){

        WebDriver driver = new ChromeDriver();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));

        try {

            log.info("Step 1: Opening the Sauce Demo");
            driver.get("https://www.saucedemo.com/");

            log.info("Step 2:Enter the username and password");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name"))).sendKeys("standard_user");

            driver.findElement(By.id("password")).sendKeys("secret_sauce");

            log.info("Step 3:Click the Login button");
            wait.until(ExpectedConditions.elementToBeClickable(By.id("login-button"))).click();

            log.info("Step 4:Checking the product page Title");
            String title = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("title"))).getText();
            log.info("Page Title:" + title);
            Assert.assertEquals(title, "Products");

            log.info("Test Passed ValidLogin Works");
        }
        catch (Exception e) {

            log.log(Level.SEVERE, "Test FAILED:" + e.getMessage(), e);
            throw e;
        }
        finally{
            driver.quit();
            log.info("Browser closed");

        }
        }
        @Test

        public  void testWrongPasswrod(){

            WebDriver driver = new ChromeDriver();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));

            try {


                log.info("Step 1: Opening the Sauce Demo");
                driver.get("https://www.saucedemo.com/");

                log.info("Step 2:Enter the username and password");
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name"))).sendKeys("standard_user");

                driver.findElement(By.id("password")).sendKeys("wrongpassword");

                log.info("Step 3:Click the Login button");
                wait.until(ExpectedConditions.elementToBeClickable(By.id("login-button"))).click();

                log.info("Step 4:Reading the error message");
                String error = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h3[data-test='error']"))).getText();
                log.info("Page error:" + error);
                Assert.assertFalse(error.isEmpty());

                log.info("error message shown for wrong password");
            }
            catch (Exception e) {

                log.log(Level.SEVERE, "Test FAILED:" + e.getMessage(), e);
                throw e;
            }
            finally{
                driver.quit();
                log.info("Browser closed");

            }
        }
    }


