package Selenium_Automation;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import LearnCorejava.CoreJavaBasicMthods;

import org.openqa.selenium.WebDriver;


public class selintroduction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//System.setProperty("webdriver.chrome.driver", "/Users/shekharpandit/Documents/chromedriver-mac-arm64/chromedriver");
		System.setProperty("webdriver.geco.driver", "/Users/shekharpandit/Documents/geckodriver");
		//WebDriver driver = new ChromeDriver();
		WebDriver driver = new FirefoxDriver();
		driver.get("http://www.rahulshettyacademy.com/");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		//System.out.println(driver.getPageSource());
		driver.close();
		
		
	}
	

}
