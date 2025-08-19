package besic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.decorators.WebDriverDecorator;

public class d1 {
	public static void main(String[] args) {
		WebDriver d=new ChromeDriver();
		
		d.get("https://www.tirabeauty.com/");
	}
}
