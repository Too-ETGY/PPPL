package com.example;

// import java.util.Objects;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChromeTest {
    
    WebDriver driver;

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testChrome() {
        driver = new ChromeDriver();
        driver.get("https://www.bing.com/");
        String searchKey = "hidup jo-";
        WebElement searchBar = driver.findElement(By.id("sb_form_q"));
        searchBar.sendKeys(searchKey);
        WebElement searchForm = driver.findElement(By.id("sb_form"));
        searchForm.submit();
        Assertions.assertEquals(searchKey + " - Search", driver.getTitle());

        // POM
        // WebDriver driver = new ChromeDriver();
        // driver.manage().window().maximize();
        // driver.get("https://www.bing.com/");
        // SearchPage searchPage = new SearchPage(driver);
        // searchPage.setSearch_bar("tembok ratapan");
        // ResultPage resultPage = searchPage.submitSearch();
        // Assertions.assertTrue(Objects.requireNonNull(resultPage.getPageTitle()).contains("tembok ratapan - Search"));
    }    

    @Test
    public void testSauce() {
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        WebElement usernameInput = driver.findElement(By.id("user-name"));
        WebElement passwordInput = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.id("login-button"));
        usernameInput.sendKeys("standard_user");
        passwordInput.sendKeys("secret_sauce");
        loginButton.submit();
        Assertions.assertEquals("https://www.saucedemo.com/inventory.html", driver.getCurrentUrl());
    }

    @Test
    public void testSaucePOM() {
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        LoginPage loginPage = new LoginPage(driver);

        loginPage.setUsername("standard_user");
        loginPage.setPassword("secret_sauce");

        ResultPage resultPage = loginPage.submitSearch();

        Assertions.assertEquals(
            "https://www.saucedemo.com/inventory.html",
            resultPage.getPageUrl()
        );

        Assertions.assertTrue(
            resultPage.getPageTitle().contains("Swag Labs")
        );
    }
        

    @Test
    public void testSauceAndIngredients() {
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");


        WebElement mainText = driver.findElement(By.xpath("//div[@class=\"login_wrapper\"]/preceding-sibling::div[text()='Swag Labs']"));
        mainText.isDisplayed();


        WebElement usernameInput = driver.findElement(By.tagName("input")) != null ? driver.findElement(By.name("user-name")) : null;
        usernameInput.isDisplayed();
        usernameInput.clear();
        usernameInput.sendKeys("standard_user");

        
        WebElement passwordInput = driver.findElement(By.xpath("//*[contains(@class, 'form_')]//input[@placeholder='Password']"));
        passwordInput.isDisplayed();
        passwordInput.clear();
        passwordInput.sendKeys("secret_sauce");


        WebElement loginButton = driver.findElement(By.className("submit-button"));
        loginButton.isDisplayed();
        loginButton.click();


        String expectedUrl = "https://www.saucedemo.com/inventory.html";
        String actualUrl = driver.getCurrentUrl();
        Assertions.assertEquals(actualUrl, expectedUrl);

        
        WebElement text = driver.findElement(By.xpath("//*[contains(text(), 'Products')]"));
        text.isDisplayed();
    }
}
