package com.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class InteractionTest {
    
    WebDriver driver;

    @BeforeEach
    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testHover() {
        driver.findElement(By.linkText("Hovers")).click();

        WebElement figure1 = driver.findElement(By.className("figure"));
        Actions action = new Actions(driver);
        action.moveToElement(figure1).perform();

        WebElement captionName = figure1.findElement(By.xpath("//div[@class='figcaption']/h5"));
        String expectedCaption = "name: user1";
        Assertions.assertEquals(expectedCaption, captionName.getText());
    }

    @Test
    public void testKeyPress() {
        driver.findElement(By.linkText("Key Presses")).click();

        WebElement inputField = driver.findElement(By.id("target"));
        inputField.sendKeys(Keys.SHIFT);

        WebElement result = driver.findElement(By.id("result"));
        String expectedResult = "You entered: SHIFT";
        Assertions.assertEquals(expectedResult, result.getText());
    }

    @Test
    public void testDragAndDrop() {
        driver.findElement(By.linkText("Drag and Drop")).click();

        WebElement columnA = driver.findElement(By.id("column-a"));
        WebElement columnB = driver.findElement(By.id("column-b"));

        Actions action = new Actions(driver);
        action.dragAndDrop(columnA, columnB).perform();

        String expectedColumnAText = "B";
        String expectedColumnBText = "A";
        Assertions.assertEquals(expectedColumnAText, columnA.getText());
        Assertions.assertEquals(expectedColumnBText, columnB.getText());
    }

}
