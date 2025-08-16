package Selenium_Automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumPractice1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "/Users/shekharpandit/Documents/chromedriver-mac-arm64/chromedriver");
		WebDriver driver = new ChromeDriver();
		// This will add implicit wait of 5 second of any element to display
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("http://www.rahulshettyacademy.com/locatorspractice/");
		System.out.println(driver.getTitle());
		
		//This line will identify user_name field and enter text : "Chandra"
		// Identifying HTML element by ID
		driver.findElement(By.id("inputUsername")).sendKeys("Chandra");
		
		// Identifying HTML element by NAME
		driver.findElement(By.name("inputPassword")).sendKeys("hello123");
		
		// Identifying HTML element by CLASSNAME. if HTML element has more than one class than any one class will do the job. But if the
		// class names are used to make xpath the all class name are required : //<tag_name>[@class='value1 value1']
		driver.findElement(By.className("signInBtn")).click();
		
		// Identifying HTML element by CSS SELECTOR. CSS SELECTOR can be formed as <tag_name>.<class_name> or <tag_name>#<id> or 
		// in general as tag_name[attribute='value']
		System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
		// when only <a> anchor is present in HTML element then link text locator can be used 
		driver.findElement(By.linkText("Forgot your password?")).click();
		
		driver.quit();
	}

}
