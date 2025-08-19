package besic;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver d=new ChromeDriver();
		
		d.get("https://www.amazon.in/");
		
		Thread.sleep(2000);
		
		d.findElement(By.tagName("input[type='text']")).sendKeys("shose");
		Thread.sleep(2000);
//		d.findElement(B33y.id("input[id='nav-search-submit-button']")).click();
	}

}
