package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class AmazonSearchPage {

    WebDriver driver;

    public AmazonSearchPage(WebDriver driver){
        this.driver = driver;
    }

    By searchBox = By.id("twotabsearchtextbox");
    By searchBtn = By.id("nav-search-submit-button");
    By results = By.cssSelector("h2 span");

    public void searchProduct(String product){

        driver.findElement(searchBox).clear();
        driver.findElement(searchBox).sendKeys(product);
        driver.findElement(searchBtn).click();
    }

    public boolean validateResults(String product){

        List<WebElement> productList = driver.findElements(results);

        for(WebElement item : productList){

            String title = item.getText().toLowerCase();

            if(title.contains(product.toLowerCase())){
                return true;
            }
        }

        return false;
    }
}