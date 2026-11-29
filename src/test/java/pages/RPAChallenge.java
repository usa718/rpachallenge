package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class RPAChallenge {

    WebDriver driver;

    By companyName = By.xpath("//label[text()='Company Name']/following-sibling::input");

    public RPAChallenge(WebDriver driver) {
        this.driver = driver;
    }

    public void openGoogle() {
        driver.get("https://www.rpachallenge.com");
    }

    public void enterCompanyName(String text) {
    	driver.findElement(companyName).sendKeys(text);
    }
}