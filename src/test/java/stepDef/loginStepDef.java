package stepDef;

import io.cucumber.java.AfterAll;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.en.*;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.example.loginPage;
import com.example.resultPage;

public class loginStepDef {

    static WebDriver driver;

    loginPage login;
    resultPage result;

    @BeforeAll
    public static void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @AfterAll
    public static void teardown() {
        driver.quit();
    }

    @Given("User is on the login page")
    public void userIsOnLoginPage() {
        driver.get("https://www.saucedemo.com/");
        login = new loginPage(driver);
    }

    @When("User enter username {string}")
    public void userEnterUsername(String username) {
        login.enterUsername(username);
    }

    @And("User enter password {string}")
    public void userEnterPassword(String password) {
        login.enterPassword(password);
    }

    @And("User click the submit button")
    public void userClickSubmitButton() {
        login.submitForm();
    }

    @Then("User is successfully redirected to the landing page")
    public void userRedirectedToLandingPage() {

        result = new resultPage(driver);

        Assert.assertEquals(
            "https://www.saucedemo.com/inventory.html",
            driver.getCurrentUrl()
        );

        Assert.assertTrue(
            result.getPageTitle().contains("Swag Labs")
        );
    }
}