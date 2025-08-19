package BesicWebDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigate {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver c=new ChromeDriver();
		
		c.get("https://www.myntra.com/");
		
		c.findElement(By.xpath("//input[@class='desktop-searchBar']")).sendKeys("shoes");
		Thread.sleep(200);
		c.findElement(By.className("span[class='myntraweb-sprite desktop-iconSearch sprites-search']")).click();
		Thread.sleep(200);
		c.navigate().back();
		Thread.sleep(200);
		c.navigate().refresh();
		
		c.navigate().to("https://www.myntra.com/shop/women");
		
	}

}
