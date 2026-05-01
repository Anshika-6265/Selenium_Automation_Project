package stepdefinitions;

import factory.DriverFactory;
import pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginSteps{

    WebDriver driver;
    LoginPage login;

    @Given("user is on login page")
    public void user_is_on_login_page() {
        driver = DriverFactory.getDriver();
        login = new LoginPage(driver);
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in/ap/signin?openid.pape.max_auth_age=0&openid.return_to=https%3A%2F%2Fwww.amazon.in%2F%3F%26tag%3Dgooginhydr1-21%26ref%3Dnav_signin%26adgrpid%3D171770161190%26hvpone%3D%26hvptwo%3D%26hvadid%3D714840681071%26hvpos%3D%26hvnetw%3Dg%26hvrand%3D8371032396018692847%26hvqmt%3De%26hvdev%3Dc%26hvdvcmdl%3D%26hvlocint%3D%26hvlocphy%3D1007765%26hvtargid%3Dkwd-3704926535%26hydadcr%3D18657_2389208%26mcid%3Da684625856e53b7aba1406fdfbcd950e%26gad_source%3D1&openid.identity=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.assoc_handle=inflex&openid.mode=checkid_setup&openid.claimed_id=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.ns=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0");
    }
    @When("user enters valid username {string}")
    public void user_enters_valid_username(String string) {
        login.enterUsername(string);
        login.clickContinueBtn();
    }
    @Then("user enters valid password {string}")
    public void user_enters_valid_password(String string) throws InterruptedException {
        login.enterPassword(string);
        login.clickSignInBtn();
        login.validation();
    }
}
