package com.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChromeTest {
    
    WebDriver driver;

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

        driver.quit();
    }    

    @Test
    public void testSauceDemo() {
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

        WebElement usernameInput = driver.findElement(By.id("user-name"));
        WebElement passwordInput = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.id("login-button"));

        usernameInput.sendKeys("standard_user");
        passwordInput.sendKeys("secret_sauce");
        loginButton.submit();

        Assertions.assertEquals("https://www.saucedemo.com/inventory.html", driver.getCurrentUrl());

        driver.quit();
    }
}
