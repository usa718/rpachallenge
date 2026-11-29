package stepsdefinitions;

//import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertTrue;
import org.openqa.selenium.WebDriver;
import io.cucumber.java.en.*;

import pages.RPAChallenge;
import utilities.DriverFactory;

public class RPAChallengeSteps {

    WebDriver driver;
    RPAChallenge rpaChallenge;

    @Given("User opens Google homepage")
    public void user_opens_google_homepage() throws InterruptedException {

        driver = DriverFactory.getDriver();

        rpaChallenge = new RPAChallenge(driver);

        rpaChallenge.openGoogle();
        Thread.sleep(15000);
    }
    
    
    @When("User enters {string}")
    public void User_enters (String searchText) throws InterruptedException {
    	rpaChallenge.enterCompanyName(searchText);
        Thread.sleep(15000);
    }

 

    @Then("Search results should be displayed")
    public void search_results_should_be_displayed() {

        assertTrue(driver.getTitle().contains("HP OmniBook"));

        DriverFactory.quitDriver();
    }
}