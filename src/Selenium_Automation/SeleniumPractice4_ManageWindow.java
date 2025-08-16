package Selenium_Automation;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumPractice4_ManageWindow {

	public static void main(String[] args) {
		//System.setProperty("webdriver.chrome.driver","/Users/shekharpandit/Documents/chromedriver-mac-arm64/chromedriver");
		ChromeDriver driver =  new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		driver.navigate().to("http://www.rahulshettyacademy.com/");
		driver.navigate().back();
		driver.navigate().forward();
		

	}

}
