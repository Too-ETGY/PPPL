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

    // Pada testCase1, setelah tombol Add diklik, 
    // Selenium langsung mencari elemen row2 tanpa jeda. 
    // Karena elemen tersebut belum sempat muncul di DOM, 
    // maka muncul NoSuchElementException, yaitu kondisi 
    // ketika Selenium tidak menemukan elemen sama sekali saat pencarian dilakukan.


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

    // Pada testCase5, Selenium sudah menggunakan WebDriverWait 
    // selama 3 detik untuk menunggu elemen menjadi visible. 
    // Namun karena dalam waktu tersebut elemen belum muncul, 
    // maka terjadi TimeoutException, yaitu kondisi ketika Selenium 
    // sudah menunggu sesuai durasi yang ditentukan, tetapi kondisi yang diharapkan tidak tercapai.


    @Test
    public void testCaseSleep() throws InterruptedException {
        driver.get("https://practicetestautomation.com/practice-test-exceptions/");

        driver.findElement(By.id("add_btn")).click();

        Thread.sleep(7000); // tunggu 7 detik

        WebElement row2 = driver.findElement(By.id("row2"));
        Assertions.assertTrue(row2.isDisplayed());
    }

    // Dengan cara ini, biasanya elemen sudah muncul sehingga tidak ada exception, 
    // tetapi waktunya selalu terbuang meskipun elemen sebenarnya sudah siap lebih cepat.


    @Test
    public void testCaseImplicitWait() {
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(5));

        driver.get("https://practicetestautomation.com/practice-test-exceptions/");

        driver.findElement(By.id("add_btn")).click();

        WebElement row2 = driver.findElement(By.id("row2"));
            
        Assertions.assertTrue(row2.isDisplayed());
    }

    // Selenium akan menunggu hingga maksimal 5 detik saat mencari elemen. 
    // Jika elemen muncul dalam rentang itu, maka pencarian berhasil tanpa exception.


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

    // Di sini Selenium akan menunggu sampai elemen benar-benar 
    // terlihat, dan langsung lanjut begitu kondisi terpenuhi.


    // KESIMPULAN: 
    // Thread.sleep() hanya memberi jeda tetap tanpa mempertimbangkan kondisi, sehingga cenderung tidak efisien.
    // Implicit wait lebih baik karena menunggu hanya saat diperlukan, tetapi berlaku global dan tidak bisa menentukan kondisi spesifik.
    // Explicit wait adalah yang paling tepat digunakan karena menunggu berdasarkan kondisi tertentu (misalnya visibility), 
    // serta lebih efisien karena tidak menunggu lebih lama dari yang diperlukan.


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
