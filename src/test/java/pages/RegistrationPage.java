package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationPage {
    private WebDriver driver;

    private By newEmail = By.xpath("//input[@id='ap_email_login']");
    private By clickContinueRegistration = By.className("a-button-input");
    private By proceedToCreateBtn = By.className("a-button-input");
    private By userPhoneNumber = By.xpath("//input[@id='ap_phone_number']");
    private By userName = By.xpath("//input[@id='ap_customer_name']");
    private By password = By.xpath("//input[@id='ap_password']");
    private By continueButton = By.xpath("//input[@id='continue']");


    public RegistrationPage(WebDriver driver)
    {
        this.driver = driver;
    }

    public void clickRegistrationContinueBtn()
    {
        driver.findElement(clickContinueRegistration).click();
    }
    public void clickProceedToCreateNewAccount()
    {
        driver.findElement(proceedToCreateBtn).click();
    }

    public void enterNewEmail(String email)
    {
        driver.findElement(newEmail).clear();
        driver.findElement(newEmail).sendKeys(email);
    }

    public void enterPhoneNumber(String phone)
    {
        driver.findElement(userPhoneNumber).clear();
        driver.findElement(userPhoneNumber).sendKeys(phone);
    }

    public void enterUserName(String user)
    {
        driver.findElement(userName).clear();
        driver.findElement(userName).sendKeys(user);
    }

    public void enterPassword(String pass)
    {
        driver.findElement(password).clear();
        driver.findElement(password).sendKeys(pass);
    }

    public void clickButton()
    {
        driver.findElement(continueButton).click();
    }
}
