package Pratice.SeleniumPractise;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Flipkart {
	
	WebDriver d;
	
	@BeforeTest
	public void initilize() {
		WebDriverManager.chromedriver().setup();
		d= new ChromeDriver();
		d.manage().window().maximize();
		
	}
	
	@Test
	public void loginTest(){

		d.get("https://www.flipkart.com/");
		WebElement search=d.findElement(By.cssSelector("input[type='text']"));
		search.click();
		search.sendKeys(Keys.chord("Mobile"+Keys.ENTER));
		WebElement mobileEle=d.findElement(By.cssSelector("div[class*='RG5Slk']"));
		String actMobileName=mobileEle.getText();
		System.out.println();
		String actualCost=d.findElement(By.xpath("//div[contains(@class,'hZ3P6w ')]")).getText();
		System.out.println(actMobileName+"   "+actualCost);

		mobileEle.click();
		Set<String> w = d.getWindowHandles();
		Iterator<String> it = w.iterator();
		String p = it.next();
		String c = it.next();
		d.switchTo().window(c);
		String expMobileName=d.findElement(By.cssSelector("span.LMizgS")).getText();
		String expMobileCost=d.findElement(By.cssSelector("div.hZ3P6w.bnqy13")).getText();
		System.out.println(expMobileName+ "   "+ expMobileCost);
		Assert.assertEquals(actualCost, expMobileCost);
		Assert.assertTrue(expMobileName.contains(actMobileName));
//		d.findElement(By.xpath("//button[text()='GO TO CART']")).click();
//		String expCartMobileName=d.findElement(By.cssSelector("div.PKPqJk a.Xd1D1s")).getText();
//		String expCartMobileCost=d.findElement(By.cssSelector("span.u7129o.Mmn1B1")).getText();
//		System.out.println(expCartMobileName+ "   "+ expCartMobileCost);
//		Assert.assertEquals(actMobileName, expCartMobileName);
				
	}
	
	@AfterTest
	public void teatDown() {
		 d.quit();
	}

}
