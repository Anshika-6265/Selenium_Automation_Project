package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginPage {

    private WebDriver driver;

    private By username = By.id("ap_email_login");
    private By password = By.id("ap_password");
    private By continueBtn = By.xpath("//input[@type='submit']");
    private By signInBtn = By.xpath("//input[@id='signInSubmit']");
    private By alertMessage = By.xpath("//h4[text()='There was a problem']");

    public LoginPage(WebDriver driver)
    {
        this.driver = driver;
    }

    public void enterUsername(String user) {
        driver.findElement(username).clear();
        driver.findElement(username).sendKeys(user);
    }

    public void enterPassword(String pass)
    {
        driver.findElement(password).clear();
        driver.findElement(password).sendKeys(pass);
    }

    public void clickContinueBtn()
    {
        driver.findElement(continueBtn).click();
    }

    public void clickSignInBtn(){
        driver.findElement(signInBtn).click();
    }

    public void validation(){
        String alertmsg=driver.findElement(alertMessage).getText();
        Assert.assertTrue(alertmsg.contains("There was a problem"));
    }
}
