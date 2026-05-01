package stepdefinitions;

import factory.DriverFactory;
import pages.RegistrationPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import java.util.List;
import java.util.Map;

public class RegistrationSteps{

    WebDriver driver;
    RegistrationPage page;

    @Given("user is on create Account Page")
    public void user_is_on_create_account_page() {
        driver = DriverFactory.getDriver();
        page = new RegistrationPage(driver);
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in/ap/register?openid.mode=checkid_setup&openid.ns=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0&openid.identity=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.claimed_id=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.ns.pape=http%3A%2F%2Fspecs.openid.net%2Fextensions%2Fpape%2F1.0&showRememberMe=true&openid.pape.max_auth_age=0&pageId=inflex&prepopulatedLoginId=&openid.assoc_handle=inflex&openid.return_to=https%3A%2F%2Fwww.amazon.in%2F%3F_encoding%3DUTF8%26ref_%3Dnav_newcust&policy_handle=Retail-Checkout");
    }

    @When("user enters new email")
    public void user_enters_new_email()
    {
        page.enterNewEmail("en22cs301152@medicaps.ac.in");
        page.clickRegistrationContinueBtn();
    }

    @And("user clicks proceed to create new account")
    public void user_clicks_proceed_to_create_new_account()
    {
        page.clickProceedToCreateNewAccount();
    }

    @Then("user enters registrationDetails")
    public void user_enters_registration_details(DataTable table) {
        List<Map<String,String>> data = table.asMaps(String.class, String.class);
        page.enterPhoneNumber(data.get(0).get("Mobile Number"));
        page.enterUserName(data.get(0).get("Name"));
        page.enterPassword(data.get(0).get("Password"));
    }

    @And("click on verify mobile number")
    public void click_on_verify_mobile_number()
    {
        page.clickButton();
    }

    @Then("user is on homePage")
    public void user_is_on_home_page() {
    }
}
