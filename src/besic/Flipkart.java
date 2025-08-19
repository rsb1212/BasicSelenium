package besic;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipkart {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ChromeDriver d=new ChromeDriver();
//		launch the flipkart application 
		d.get("https://www.flipkart.com/");

//		to maximiz the web page
		d.manage().window().maximize();
		
//		search element -mobile and perrform action -click on mobile image
//		d.findElement(By.cssSelector("img[alt='Mobiles']")).click();
		
		d.findElement(By.xpath("//img[@alt='Mobiles']")).click();
		
	}

}
