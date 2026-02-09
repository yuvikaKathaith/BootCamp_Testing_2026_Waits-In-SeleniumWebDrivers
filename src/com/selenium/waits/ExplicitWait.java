package com.selenium.waits;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import library.Reusability;
import utility.Helper;

public class ExplicitWait {
	
	public WebDriver driver;
	
	@Test
	public void DemoExplict() {
		driver = Helper.startBrowser("Chrome");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.easycalculation.com/");
		Reusability.capturedScreenShot(driver, "1. Launch Application - TakeScreenShot");
		driver.findElement(By.name("q")).sendKeys("Delhi" + Keys.ENTER);
		Reusability.capturedScreenShot(driver, "2. Enter Name - TakeScreenShot");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement myLink = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='#']")));
		myLink.click();
		Reusability.capturedScreenShot(driver, "3. Launch Application - TakeScreenShot");
		
		driver.quit();
	}
}
