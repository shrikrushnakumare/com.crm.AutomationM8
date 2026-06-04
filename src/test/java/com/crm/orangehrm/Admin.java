package com.crm.orangehrm;

import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Admin {
	@Test
	public void admin() throws  InterruptedException {
		ChromeOptions options= new ChromeOptions();
		options.addArguments("--disable-notifications");
		
		ChromeDriver driver= new ChromeDriver(options);
//		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
					
	
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']")).click();
		driver.findElement(By.xpath("//span[text()='Admin']")).click();
		
//		userole
		driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[@class='oxd-select-text oxd-select-text--active']")).click();
		Thread.sleep(1000);
		Actions act= new Actions(driver);
		act.keyDown(Keys.DOWN).perform();

//		empName=
		driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("a");
		Thread.sleep(5000);
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		act.keyDown(Keys.DOWN).keyDown(Keys.DOWN).keyDown(Keys.ENTER).perform();
		
//		status
		driver.findElement(By.xpath("(//div[@class='oxd-select-text-input'])[2]")).click();
		Thread.sleep(2000);
		act.keyDown(Keys.DOWN).click().perform();
		
		Random r = new Random();
		int  num = r.nextInt(10000);
		
//		username
		String username ="Krish"+num;
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]")).sendKeys(username);

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
//		password		
		driver.findElement(By.xpath("(//input[@type='password'])[1]")).sendKeys("Krish@123");
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@type='password'])[2]")).sendKeys("Krish@123");
		Thread.sleep(1000);
//		submit
		driver.findElement(By.xpath("(//button[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space'])")).click();
		
		//store username
		List<WebElement> found = driver.findElements(By.xpath("//div[text()='"+username+"']"));
		
	}
	
}
