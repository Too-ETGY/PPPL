package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class loginPage extends basePage {

    private WebDriver driver;

    public loginPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    // Locator
    By usernameField = By.id("user-name");
    By passwordField = By.id("password");
    By submitButton = By.id("login-button");

    // Mengisi username
    public void enterUsername(String username) {
        sendKeys(usernameField, username);
    }

    // Mengisi password
    public void enterPassword(String password) {
        sendKeys(passwordField, password);
    }

    public void submitForm() {
        click(submitButton);
    }
}