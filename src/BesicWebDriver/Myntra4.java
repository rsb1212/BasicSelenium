package BesicWebDriver;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.grid.jmx.ManagedAttribute;

public class Myntra4 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver c=new ChromeDriver();
		
		c.get("https://www.myntra.com/");
		c.manage().window().maximize();
		Thread.sleep(2000);
//		String acurl=c.getCurrentUrl();
//		System.out.println(acurl);
		
		c.findElement(By.cssSelector("input[placeholder='Search for products, brands and more']")).sendKeys("sunglasses");
		c.findElement(By.cssSelector("span[class='myntraweb-sprite desktop-iconSearch sprites-search']")).click();
		Thread.sleep(2000);
		c.findElement(By.cssSelector("img[alt=Mast & Harbour Men Black Lens & Silver-Toned Sunglasses With UV Protected Lens']")).click();
		
		
//		to check how many tag are open
		
		String acurltitle=c.getTitle();
		System.out.println(acurltitle);
		Thread.sleep(2000);
		Set<String> ids = c.getWindowHandles();
		System.out.println(ids);
		
		for (String string : ids) {
			String titles=c.switchTo().window(acurltitle).getTitle();
			System.out.println(titles);
		}
	}
	
}
