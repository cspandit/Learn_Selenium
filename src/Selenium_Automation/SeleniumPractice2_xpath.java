package Selenium_Automation;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class SeleniumPractice2_xpath {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "/Users/shekharpandit/Documents/chromedriver-mac-arm64/chromedriver");
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://www.rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.linkText("Forgot your password?")).click();
		
		// General syntax for xpath is //<tag_name>[@attribute='value']
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("John");
		
		//User general CSS selector format <tag_name>[attribute='value']
		driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("cspandit123@gmail.com");
		
		// clear() method clears any text already present inside a text field 
		driver.findElement(By.cssSelector("input[placeholder='Email']")).clear();
		
		//Index can be used if it is encountered that xpath constructed use a attribute appears in multiple element: //<tag_name>[@attribute='value'][index]
		driver.findElement(By.xpath("//input[@type='text'][2]")).sendKeys("test@gmail.com");
		driver.findElement(By.xpath("//input[@type='text'][3]")).sendKeys("9663822448");
		
		//Index can be used if it is encountered that CSS Selector constructed use a attribute appears in multiple element: //<tag_name>[@attribute='value']:nth-child(3)
		// Note that index for xpath and css selector may vary sometime because of hidden element. Index based locator should be our last option
		//driver.findElement(By.xpath("input[type='text']:nth-child(3)")).clear();
		driver.findElement(By.xpath("//input[@type='text'][3]")).clear();
		driver.findElement(By.xpath("//input[@type='text'][3]")).sendKeys("9663822449");
		
		//x xpath can also be formed using just tag name form parent to child node. It always start with '//' following '/'
	    driver.findElement(By.xpath("//form/input[3]")).clear();
	    driver.findElement(By.xpath("//form/input[3]")).sendKeys("000000000");
	    Thread.sleep(1000);
	    System.out.println(driver.findElement(By.xpath("//form/h2")).getText());
	    driver.findElement(By.className("reset-pwd-btn")).click();
	    String password =  getPassword(driver.findElement(By.cssSelector("p[class='infoMsg']")).getText());
	    //CSS SELECTOR can be formed as <tag_name>.<class_name> where <tag_name> is optional and can be.
	    // This can be written using xPath as : //button[@class='go-to-login-btn']
	    // This can be written using xPath and regular expression as :  //button[contains(@class, 'login')]
	    // This can be written using xPath of parent element and regular expression as :  //div[contains(@class,'pwd')]/button[1]
	    driver.findElement(By.cssSelector(".go-to-login-btn")).click();
	    
		
	    driver.findElement(By.cssSelector("#inputUsername")).sendKeys("rahul");
	    //This is regular expression in case of CSS selector.  I will match any value that start with 'Pass'.
	    driver.findElement(By.cssSelector("input[placeholder*='Pass']")).sendKeys(password);
	    Thread.sleep(1000);
	    driver.findElement(By.id("chkboxOne")).click();
	    Thread.sleep(2000);
	    //This is regular expression in case of xPath.  I will match any number of class values after submit
	    driver.findElement(By.xpath("//button[contains(@class,'submit')]")).click();
	    
	    // This we could have done using By.tagName("p"), given that p is the unique tagName in the page 
	    System.out.println(driver.findElement(By.xpath("//div[contains(@class,'login')]/p")).getText());
	    // Button can be identified with its name(text). Note tag name in case of all the xpath can be optional by putting star. //*[text()='Log Out']
	    driver.findElement(By.xpath("//button[text()='Log Out']")).click();
	    driver.quit();	
		
	}
	public static String getPassword(String password_text) {
		String [] words = password_text.split("'");
		return words[1];
		
	}

}
