package BesicWebDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class besic {
	public static void main(String args[]) throws InterruptedException {
		
		ChromeDriver c=new ChromeDriver();
		
		c.get("https://www.ajio.com/");
		
		String actualtitle=c.getTitle();
		System.out.println(actualtitle);
		Thread.sleep(2000);
		c.findElement(By.className("input[class='react-autosuggest__input react-autosuggest__input--open']")).sendKeys("prefume");
		Thread.sleep(2000);
		c.findElement(By.className("span[class='ic-search']")).click();
	}
}
