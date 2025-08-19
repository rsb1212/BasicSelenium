package besic;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Absulut {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
ChromeDriver d=new ChromeDriver();
		
		d.get("file:///C:/Users/rahul/OneDrive/Desktop/Arr/Absulut.html");
		
		d.findElement(By.xpath("html/body/div[2]/input[2]")).sendKeys("rahul");
		
	}

}
