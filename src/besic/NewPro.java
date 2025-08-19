package besic;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewPro {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
ChromeDriver d=new ChromeDriver();
		
		d.get("https://www.letcode.in/test");
		
		d.findElement(By.linkText("Sign up")).click();
		
		d.findElement(By.linkText("name")).sendKeys("Rahul");
		
		d.findElement(By.linkText("email")).sendKeys("rbhagat2175@gmail.com");
	}

}
