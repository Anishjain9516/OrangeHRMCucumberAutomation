// ...existing code...
package stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import Loginpage.LoginPage00;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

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
    // ...existing code...

    @When("the user clicks on the {string} sidemenu button")
    public void the_user_clicks_on_the_sidemenu_button(String menuName) {
        loginPage.clickSideMenu(menuName);
    }

    @Then("the {string} page should be displayed")
    public void the_page_should_be_displayed(String pageName) {
        assertTrue(loginPage.isPageDisplayed(pageName));
    }

    @When("the user clicks on the {string} button")
    public void the_user_clicks_on_the_button(String buttonName) {
        loginPage.clickButton(buttonName.trim());
    }

    @Then("the Pop-Up should be displayed")
    public void the_pop_up_should_be_displayed() {
        assertTrue(loginPage.isPopUpDisplayed());
    }

    @When("the user clicks on the Cancel button")
    public void the_user_clicks_on_the_cancel_button() {
        loginPage.clickCancelOnPopUp();
    }

    @Then("the pop-up should be closed")
    public void the_pop_up_should_be_closed() {
        assertTrue(loginPage.isPopUpClosed());
    }

// ...existing code...
}
// ...existing code...