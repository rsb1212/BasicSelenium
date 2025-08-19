package BesicWebDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class PantaloonAssi {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver c=new ChromeDriver();
		Thread.sleep(2000);
//		maximize the windows
		c.manage().window().maximize();
//		launch the url
		c.get("https://www.pantaloons.com/");
		Thread.sleep(2000);
//		click on search text bar and send key sunglass
		c.findElement(By.cssSelector("input[placeholder='Search for products and more...']")).sendKeys("sunglass");
		Thread.sleep(2000);
//		click on search icon
		c.findElement(By.cssSelector("div[class='search-bar-content-textSearch-icon']")).click();
		
		Thread.sleep(2000);
//		click on image
		c.findElement(By.cssSelector("img[src='https://imagescdn.pantaloons.com/img/app/product/8/878086-10516364.jpg?q=75&auto=format&w=250&h=400?q=75&auto=format&w=250&h=400']")).click();
		Thread.sleep(2000);
//		click on add button
		c.findElement(By.xpath("//span[text()='ADD TO BAG']")).click();
//		naviget previse page
		Thread.sleep(2000);
		c.navigate().back();
		Thread.sleep(2000);
		c.findElement(By.tagName("//span[text()='BRANDS']")).click();
	}

}
