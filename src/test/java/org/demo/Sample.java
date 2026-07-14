package org.demo;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sample {

	static WebDriver driver;

	@Test
	public void test11() {
		driver = new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
		boolean b = driver.getTitle().contains("Hotel");
		Assert.assertTrue("Verify home page title", b);
		WebElement txtUserName = driver.findElement(By.id("username"));
		txtUserName.sendKeys("greens");
		String username = txtUserName.getDomProperty("value");
		Assert.assertEquals("Verify username", "greens", username);
		WebElement txtPassword = driver.findElement(By.id("password"));
		txtPassword.sendKeys("hello");
		WebElement btnLogin = driver.findElement(By.name("login"));
		btnLogin.click();
		driver.quit();
	}

	@Test
	public void test() {
		System.out.println("done");
	}

}
