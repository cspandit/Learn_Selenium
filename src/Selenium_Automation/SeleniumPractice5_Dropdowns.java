package Selenium_Automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class SeleniumPractice5_Dropdowns {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//System.setProperty("webdriver.chrome.driver","/Users/shekharpandit/Documents/chromedriver-mac-arm64/chromedriver");
		ChromeDriver driver =  new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.get("http://www.rahulshettyacademy.com/dropdownsPractise/");
		// Static dropdowns will have tag name as 'select' and these dropdowns are handled using selenium's Select class which takes 
		// WebElement object as argument. Select object has various method to select option and get select options
		WebElement static_dropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		Select dropdown =  new Select(static_dropdown);
		dropdown.selectByIndex(1);
		System.out.println(dropdown.getFirstSelectedOption().getText());
		dropdown.selectByVisibleText("AED");
		System.out.println(dropdown.getFirstSelectedOption().getText());
		dropdown.selectByValue("USD");
		System.out.println(dropdown.getFirstSelectedOption().getText());
		
		
		//dropdowns with click
		driver.findElement(By.id("divpaxinfo")).click();
		Thread.sleep(2000);
		for (int i = 0; i<2; i++) {
			driver.findElement(By.id("hrefIncAdt")).click();
		}
		driver.findElement(By.id("btnclosepaxoption")).click();
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
		
		//Dynamic dropdowns - Status of such dropdowns will depends on some user actions
		//a[@text='Bengaluru (BLR)']
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@text='Bengaluru (BLR)']")).click();
		Thread.sleep(2000);
		//Below index is used. Bengaluru (BLR) appears in two in both 1st and 2nd dropdowns and 2nd dropwdown open only when user has selected any item in 1st dropdown
		driver.findElement(By.xpath("(//a[@text='Bengaluru (BLR))[2]']")).click(); 
		//Using linkedText
		driver.findElement(By.linkText("Adampur (AIP)")).click();
		//Using parent to child xPath - Xpath of any unique parent  + xPath of unique child
		driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_destinationStation1_CTNR']//a[@text='Adampur (AIP)']")).click();
		Thread.sleep(2000);
		
		driver.quit();
	}

}
