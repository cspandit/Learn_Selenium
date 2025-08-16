package Selenium_Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;


public class SeleniumPractice7_Dropdown_Checkbox {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://www.rahulshettyacademy.com/dropdownsPractise/");
		Assert.assertFalse(driver.findElement(By.cssSelector("input[id*='friendsandfamily']")).isSelected());
		driver.findElement(By.cssSelector("input[id*='friendsandfamily']")).click();
		Assert.assertTrue(driver.findElement(By.cssSelector("input[id*='friendsandfamily']")).isSelected());
		Assert.assertEquals(driver.findElements(By.cssSelector("input[type='checkbox']")).size(), 6);
		
		/*Enable Disable. some selenium is enabled and disabled method doesn't work. This case happen when
		though field looks like disabled but gets enabled when clicked. To handle such situation we need to look 
		for any attribute whose value is getting enabled or disabled and validate same  */
		System.out.println(driver.findElement(By.id("ctl00_mainContent_view_date2")).isEnabled());
		System.out.println(driver.findElement(By.id("Div1")).getDomAttribute("style"));
		driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();
		Assert.assertTrue(driver.findElement(By.id("Div1")).getDomAttribute("style").contains("1"));
		Thread.sleep(2000);
		
		driver.quit();
		
		//Assignments
		WebDriver driver1 = new ChromeDriver();
		driver1.manage().window().maximize();
		driver1.get("https://rahulshettyacademy.com/AutomationPractice/");
		Assert.assertFalse(driver1.findElement(By.id("checkBoxOption1")).isSelected());
		Assert.assertFalse(driver1.findElement(By.id("checkBoxOption2")).isSelected());
		Assert.assertFalse(driver1.findElement(By.id("checkBoxOption3")).isSelected());
		Thread.sleep(2000);
		driver1.findElement(By.id("checkBoxOption1")).click();
		driver1.findElement(By.id("checkBoxOption2")).click();
		driver1.findElement(By.id("checkBoxOption3")).click();
		Assert.assertTrue(driver1.findElement(By.id("checkBoxOption1")).isSelected());
		Assert.assertTrue(driver1.findElement(By.id("checkBoxOption2")).isSelected());
		Assert.assertTrue(driver1.findElement(By.id("checkBoxOption3")).isSelected());
		Thread.sleep(2000);
		driver1.findElement(By.id("checkBoxOption1")).click();
		driver1.findElement(By.id("checkBoxOption2")).click();
		driver1.findElement(By.id("checkBoxOption3")).click();
		Assert.assertFalse(driver1.findElement(By.id("checkBoxOption1")).isSelected());
		Assert.assertFalse(driver1.findElement(By.id("checkBoxOption2")).isSelected());
		Assert.assertFalse(driver1.findElement(By.id("checkBoxOption3")).isSelected());
		
		Assert.assertEquals(driver1.findElements(By.xpath("//input[@type='checkbox']")).size(), 3);
		driver1.quit();
		
	}

}
