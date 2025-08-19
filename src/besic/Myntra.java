package besic;

import java.awt.RenderingHints.Key;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Myntra {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ChromeDriver d=new ChromeDriver();
//		launch the flipkart application 
		d.get("https://www.myntra.com/");

//		to maximiz the web page
		d.manage().window().maximize();
		
		
		WebElement a = d.findElement(By.className("desktop-searchBar"));//store in varable  return type of fimdElemnt is WebElement
		a.sendKeys("perfumes");
		a.sendKeys(Keys.ENTER);
		
		d.findElement(By.cssSelector("img[alt='Park Avenue Signature Collection Voyage Amazon Woods Intense Premium Perfume Spray 120 ml']")).click();
		}
}
