package besic;

import org.openqa.selenium.By;
import org.openqa.selenium.By.ByLinkText;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewProAjio {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver c=new ChromeDriver();
//		
		c.get("https://www.jio.com/");
//		maximize the window
		c.manage().window().maximize(); 
		
//		wait
		Thread.sleep(2000);
		
		
//		c.findElement(By.linkText("Mobile")).click();
		
//		c.findElement(By.partialLinkText("Mobi")).click();
		
		Thread.sleep(2000);
		
//		withought declear theard we get exception NosuchElementisFound
		
//		c.findElement(By.linkText("True 5G")).click();
//		c.findElement(By.partialLinkText("True")).click();
		
		Thread.sleep(2000);
		c.findElement(By.linkText("JioFiber")).click();
		}

}
