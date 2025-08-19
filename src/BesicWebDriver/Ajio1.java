package BesicWebDriver;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ajio1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		ChromeDriver c=new ChromeDriver();
		
		c.get("https://www.ajio.com/");
		c.manage().window().maximize();
		Thread.sleep(2000);
		
		c.findElement(By.cssSelector("input[name='searchVal']")).sendKeys("wathechs");
		Thread.sleep(2000);
		c.findElement(By.cssSelector("input[aria-label='Search Ajio']")).click();
		
		Thread.sleep(2000);
		Set<String> ids=c.getWindowHandles();
		System.out.println(ids);
//		to click no img
			for(String a:ids) {
				String b=c.switchTo().window(a).getCurrentUrl();
				System.out.println(b);
//				if(url.contains("Buy Voyage Unisex Square Sunglasses 58157MG2970 - Sunglasses for Unisex 10748540 | M"));
			}
			
	}

}
