package com.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitTest {
    
    WebDriver driver;

    @BeforeEach
    public void setup() {
        driver = new ChromeDriver();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
    
    @Test
    public void testCase1() {
        driver.get("https://practicetestautomation.com/practice-test-exceptions/");

        driver.findElement(By.xpath("//*[@id=\"add_btn\"]")).click();

        Assertions.assertThrows(
            org.openqa.selenium.NoSuchElementException.class, 
            () -> driver.findElement(By.id("row2"))
        );
    }

    @Test
    public void testCase5() {
        driver.get("https://practicetestautomation.com/practice-test-exceptions/");

        driver.findElement(By.xpath("//*[@id=\"add_btn\"]")).click();

        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(3));

        Assertions.assertThrows(
            org.openqa.selenium.TimeoutException.class, 
            () -> wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("row2")))
        );
    }

    @Test
    public void testCaseSleep() throws InterruptedException {
        driver.get("https://practicetestautomation.com/practice-test-exceptions/");

        driver.findElement(By.id("add_btn")).click();

        Thread.sleep(7000); // tunggu 7 detik

        WebElement row2 = driver.findElement(By.id("row2"));
        Assertions.assertTrue(row2.isDisplayed());
    }

    @Test
    public void testCaseImplicitWait() {
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(5));

        driver.get("https://practicetestautomation.com/practice-test-exceptions/");

        driver.findElement(By.id("add_btn")).click();

        WebElement row2 = driver.findElement(By.id("row2"));

        Assertions.assertTrue(row2.isDisplayed());
    }

    @Test
    public void testCaseExplicitWait() {
        driver.get("https://practicetestautomation.com/practice-test-exceptions/");

        driver.findElement(By.id("add_btn")).click();

        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
        WebElement row2 = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("row2"))
        );

        Assertions.assertTrue(row2.isDisplayed());
    }

    // KESIMPULAN: 
    // Thread.sleep() hanya memberi jeda tetap tanpa mempertimbangkan kondisi, sehingga cenderung tidak efisien.
    // Implicit wait lebih baik karena menunggu hanya saat diperlukan, tetapi berlaku global dan tidak bisa menentukan kondisi spesifik.
    // Explicit wait adalah yang paling tepat digunakan karena menunggu berdasarkan kondisi tertentu (misalnya visibility), serta lebih efisien karena tidak menunggu lebih lama dari yang diperlukan.

    @Test
    public void testCase2() {
        driver.get("https://practicetestautomation.com/practice-test-exceptions/");

        driver.findElement(By.id("add_btn")).click();

        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));
        WebElement input2 = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='row2']//input"))
        );
        input2.sendKeys("Test");

        Assertions.assertThrows(
            org.openqa.selenium.ElementNotInteractableException.class,
            () -> {
                WebElement saveButton = driver.findElement(By.name("Save"));
                saveButton.click();
            }
        );
    }

    @Test
    public void testCase3() {
        driver.get("https://practicetestautomation.com/practice-test-exceptions/");

        WebElement input1 = driver.findElement(By.xpath("//*[@id='row1']//input"));

        Assertions.assertThrows(
            org.openqa.selenium.InvalidElementStateException.class,
            () -> {
                input1.clear();
            }
        );
    }

    @Test
    public void testCase4() {
        driver.get("https://practicetestautomation.com/practice-test-exceptions/");

        WebElement instruction = driver.findElement(By.id("instructions"));

        driver.findElement(By.id("add_btn")).click();

        Assertions.assertThrows(
            org.openqa.selenium.StaleElementReferenceException.class,
            () -> {
                instruction.isDisplayed();
            }
        );
    }
}
