package BesicWebDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.grid.jmx.ManagedAttribute;

public class myntra2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver c=new ChromeDriver();
		
		c.get("https://www.myntra.com/");
		c.manage().window().maximize();
		Thread.sleep(2000);
		
		c.findElement(By.cssSelector("input[placeholder='Search for products, brands and more']")).sendKeys("sunglasses");
//		click on search icon
		c.findElement(By.cssSelector("span[class='myntraweb-sprite desktop-iconSearch sprites-search']")).click();
//		
		String parentId=c.getWindowHandle();
		System.out.println(parentId);
//		to click no img
		c.findElement(By.cssSelector("img[alt='Vincent Chase Women Round Sunglasses With UV Protected Lens']")).click();
	}

}
