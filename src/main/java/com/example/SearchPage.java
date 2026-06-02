package com.example;

import org.openqa.selenium.WebDriver;

public class SearchPage extends BasePage {

    public SearchPage(WebDriver driver) {
        super(driver);
    }

    public void setSearchBar(String term) {
        type(Locators.SEARCH_BAR, term);
    }

    public ResultPage submitSearch() {
        find(Locators.SEARCH_FORM).submit();
        return new ResultPage(driver);
    }
}