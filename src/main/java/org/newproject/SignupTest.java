package org.newproject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

import java.time.Duration;

public class SignupTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://dev.hellobooks.ai/login");
    }

    @Test
    public void signupHappyPath() throws InterruptedException {
        // Fill valid email and password
        String email = "jaychawla123tupmail@gmail.com";
        WebElement emailInput = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(By.id("input_your_working_email")));


        emailInput.sendKeys(email);



        //driver.findElement(By.id("input_your_working_email")).sendKeys(email);



        driver.findElement(By.id("input_password")).sendKeys("7987201721@#Jay");

        // Click signup

        //driver.findElement(By.xpath("//button[contains(text(),'Sign In')]")).click();

        WebElement signInBtn = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[normalize-space(.)='Sign In' or contains(normalize-space(.),'Sign In')]")));
        signInBtn.click();

        // Wait for page load (better to use explicit wait)
        Thread.sleep(5000);

        // Check if redirected to onboarding or dashboard
        }


    @AfterMethod
            public void teardown() {
                driver.quit();
            }
        }
        // System.out.println("Signup completed for: " + email);

