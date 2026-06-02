package com.example;

import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void setUsername(String username) {
        type(Locators.LOGIN_USERNAME, username);
    }

    public void setPassword(String password) {
        type(Locators.LOGIN_PASSWORD, password);
    }

    public ResultPage submitSearch() {
        click(Locators.LOGIN_BUTTON);
        return new ResultPage(driver);
    }
}