package module2programs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DOAT_ItemNmbers {

	public static void main(String[] args) {
	 	
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        // STEP 1: Open APPLICATION URL (NOT Okta)
        driver.get("https://rh-doat2-ui-v1-development.rhapsodynonprod.com/");
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        // STEP 2: Wait for Okta login page
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("okta-signin-username")));

        String username = System.getenv("APP_USERNAME");
        String password = System.getenv("APP_PASSWORD");

        if (username == null || password == null) {
            throw new RuntimeException("Environment variables APP_USERNAME / APP_PASSWORD not set");
        }

        // STEP 3: Enter Okta credentials
        driver.findElement(By.id("okta-signin-username")).sendKeys(username);
        driver.findElement(By.id("okta-signin-password")).sendKeys(password);
        driver.findElement(By.id("okta-signin-submit")).click();

     

        

	  
	}

}
