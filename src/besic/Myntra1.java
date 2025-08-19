package besic;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Myntra1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver c=new ChromeDriver();
		
		c.get("https://www.myntra.com/");
		
		c.findElement(By.xpath("//input[@class='desktop-searchBar']")).sendKeys("shoes");
		
	}

}
