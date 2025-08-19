package besic;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewPro3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver d=new ChromeDriver();
		
		d.get("https://www.ajio.com/");
		
		d.manage().window().maximize(); 
		
		
//		d.findElement(By.name("searchVal\")).sendKey("dfk");
		d.findElement(By.name("searchVal")).sendKeys("watches");
		
	}

}
