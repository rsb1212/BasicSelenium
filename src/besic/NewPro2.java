package besic;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewPro2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
ChromeDriver d=new ChromeDriver();
		
		d.get("https://www.pantaloons.com/");
		
//		d.findElement(By.linkText("")).click();
		
		
//	 to search the element search icon in the web page & preform action clicking search text fild  and search walletes
		d.findElement(By.cssSelector("input[placeholder='Search for products and more...']")).sendKeys("perfume");
//	 to search the element search icon in the web page & preform action clicking search text fild 
		d.findElement(By.className("search-bar-content-textSearch-icon")).click();
		
		d.findElement(By.tagName("Product image of Layer'r Wottagirl! Amber Kiss Body Splash")).click();
	}

}
