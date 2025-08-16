package Selenium_Automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumPractice3_siblings {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "/Users/shekharpandit/Documents/chromedriver-mac-arm64/chromedriver");
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://www.rahulshettyacademy.com/AutomationPractice/");
		
		//Parent to child : //header/div/button[1]
		//Child to parent : //header/div/button[1]/parent::div
		//header/div/button[1]/following-sibling::button[1] - this situation arises when say we want to click next appearing button without knowing 
		//what is the button
		
	
		System.out.println(driver.findElement(By.xpath("//header/div/button[1]/following-sibling::button[1]")).getText());

	}

}
