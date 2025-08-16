package Selenium_Automation;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.*;

public class SeleniumPractice8_Wait {

	public static void main(String[] args) throws InterruptedException {
		/*There are four different we can put in to achieve synchornisation
		 1. Implicit wait - This is global wait. Wait n seconds before throw error. 
		 Implicit wait may cause a situation where web page performance issue is not captured  
		 2. Explicit wait  - This wait is generally applied in case of any particular scenario and it doesn't have global affect.
		 This is achieve through WebDriverWait class object and its receive object ExpectedConditions
		 3.Thread sleep - This is hard sleep in java. 
		 4. Fluent Wait - Explicit wait can be achieved through WebDriverWait and Fluent wait. Fluent wait takes wait time and polling 
		 time and it looks for if web element object loaded at regular interval of polling time
		 */ 
		WebDriver driver = new ChromeDriver();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		
		String []itemsNeeded = {"Cucumber", "Brocolli", "Beetroot"};
		driver.get("https://rahulshettyacademy.com/seleniumPractise/");
		Thread.sleep(3000);
		getItems(driver, itemsNeeded);
		driver.findElement(By.cssSelector("img[alt='Cart']")).click();
		driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@class='promoCode']")));
		driver.findElement(By.xpath("//input[@class='promoCode']")).sendKeys("rahulshettyacademy");
		
		driver.findElement(By.xpath("//button[text()='Apply']")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@class='promoInfo']")));
		Assert.assertEquals(driver.findElement(By.xpath("//span[@class='promoInfo']")).getText(), "Code applied ..!");
		
		driver.quit();
		
		
		
	}
	public static void getItems(WebDriver driver, String [] items) {
		List<WebElement> Product_elements = driver.findElements(By.cssSelector("h4.product-name"));
		
		for(int i=0; i<Product_elements.size(); i++) {
			String [] name = Product_elements.get(i).getText().split(" ");
			for(int j=0; j<items.length; j++) {
				if (name[0].equals(items[j])){
					driver.findElements(By.xpath("//button[text()='ADD TO CART']")).get(i).click();
				}
			}
			
		}
		
		
		
	}

}
