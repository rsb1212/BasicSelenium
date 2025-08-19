package BesicWebDriver;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.grid.jmx.ManagedAttribute;

public class myntra3 {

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
		Set<String> parentchild=c.getWindowHandles();
		System.out.println(parentchild);
//		to click no img
		c.findElement(By.cssSelector("img[alt='Voyage Unisex Square Sunglasses 58157MG2970']")).click();
		Thread.sleep(2000);
		
		Set<String> ids = c.getWindowHandles();
		System.out.println(ids);
		
		for (String string : ids) {
			
			String titles=c.switchTo().window(string).getTitle();
			System.out.println(titles);
			if(titles.contains("Buy Voyage Unisex Square Sunglasses 58157MG2970 - Sunglasses for Unisex 10748540 | M"));
		}

		
		Thread.sleep(2000);
//		child windows
		c.findElement(By.xpath("//div[text()='ADD TO BAG']")).click();
		Thread.sleep(2000);
		c.findElement(By.xpath("//span[text()='GO TO BAG']")).click();
//		c.close();
		
		
//		parent windows
		
		c.findElement(By.xpath("//label[text()='Girls']")).click();
	}

}
