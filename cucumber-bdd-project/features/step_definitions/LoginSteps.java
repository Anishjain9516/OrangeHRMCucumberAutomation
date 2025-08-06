package stepdefinitions;

import Loginpage.LoginPage00;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.Assert.*;

public class LoginSteps {
    WebDriver driver;
    LoginPage00 loginPage;

    @Given("I am on the login page")
    public void i_am_on_the_login_page() {
        driver = new ChromeDriver();
        loginPage = new LoginPage00(driver);
        loginPage.goToLoginPage("https://opensource-demo.orangehrmlive.com/");
    }

    @When("I login with username {string} and password {string}")
    public void i_login_with_username_and_password(String username, String password) {
        loginPage.validLogin(username, password);
    }

    @Then("I should see the dashboard")
    public void i_should_see_the_dashboard() {
        String dashboardText = loginPage.getDashboardText();
        assertEquals("Dashboard", dashboardText);
        driver.quit();
    }

    @When("I login with invalid username {string} and password {string}")
    public void i_login_with_invalid_username_and_password(String username, String password) {
        loginPage.invalidLogin(username, password);
    }

    @Then("I should see invalid credentials message")
    public void i_should_see_invalid_credentials_message() {
        String msg = loginPage.getInvalidMessage();
        assertEquals("Invalid credentials", msg);
        driver.quit();
    }
}