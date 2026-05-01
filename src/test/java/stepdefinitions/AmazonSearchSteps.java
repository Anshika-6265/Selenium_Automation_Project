package stepdefinitions;

import pages.AmazonSearchPage;
import utilities.ExcelReader;
import factory.DriverFactory;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import java.util.List;

public class AmazonSearchSteps {

    WebDriver driver;
    AmazonSearchPage amazonPage;

    @Given("user is on Amazon homepage")
    public void openAmazon(){

        driver = DriverFactory.getDriver();
        driver.get("https://www.amazon.com");

        amazonPage = new AmazonSearchPage(driver);
    }

    @When("user searches products from Excel")
    public void searchProducts() throws Exception {

        List<String> products = ExcelReader.getProductData(
                "amazon_assignment/src/test/resources/testdata/AmazonProduct.xlsx");

        for(String product : products){
            amazonPage.searchProduct(product);
            boolean result = amazonPage.validateResults(product);
            if(result){
                System.out.println(product + " -> FOUND");
            }
            else{
                System.out.println(product + " -> NOT FOUND");
            }
        }
    }
    @Then("search results should be validated")
    public void validateResults(){
        System.out.println("Search validation completed");
    }
}
