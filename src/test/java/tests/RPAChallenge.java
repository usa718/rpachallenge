package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class RPAChallenge{

    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://rpachallenge.com");
        Thread.sleep(5000);

        
        driver.findElement(
        	    By.xpath("//label[text()='Company Name']/following-sibling::input")).sendKeys("Khan LLC");
        WebElement companyNameField = driver.findElement(
        	    By.xpath("//label[contains(text(),'Company Name')]/following::input[1]"));

        	String actualValue = companyNameField.getAttribute("value");

        	Assert.assertEquals(actualValue, "Khan LLC",
        	        "Company Name is incorrect");
        

       // driver.findElement(By.xpath("//*[@id=\"twotabsearchtextbox\"]"))
       //       .sendKeys(Keys.ENTER);

        Thread.sleep(5000);
        
        System.out.println(driver.getTitle());
        
        //Thread.sleep(30000);
        //driver.findElement(By.partialLinkText("HP OmniBook")).click();
        
        Thread.sleep(5000);
        driver.quit();
    }
}