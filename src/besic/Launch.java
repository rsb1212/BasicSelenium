package besic;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
//c+s+o
public class Launch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver d=new ChromeDriver();
		
		d.get("https://www.letcode.in/test");
		
		d.findElement(By.linkText("Sign up")).click();
		
		d.findElement(By.id("name")).sendKeys("Rahul");
		
		d.findElement(By.id("email")).sendKeys("rbhagat2175@gmail.com");
		
		d.findElement(By.id("pass")).sendKeys("pune123");
		
		d.findElement(By.id("agree")).click();
		
//		d.findElement(By.className("class=\"button is-primary\"")).click();
		
		d.findElement(By.xpath("//button[text ()='SIGN UP']")).click();
		
		

	}

}
