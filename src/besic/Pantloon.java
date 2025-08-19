package besic;
import org.openqa.selenium.By;
import org.openqa.selenium.By.ByClassName;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Pantloon {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver c=new ChromeDriver();
		
		c.get("https://www.pantaloons.com/");
		
		
		c.manage().window().maximize();
		
		 WebElement w = c.findElement(By.cssSelector("input[placeholder='Search for products and more...']"));
		
		 
		w.sendKeys("perfume");
		w.sendKeys(Keys.ENTER);
		
		c.findElement(By.className("//select[@class='MuiSelect-root MuiSelect-select MuiInputBase-input MuiInput-input']")).click();
		
		WebElement WebElement = c.findElement(By.cssSelector("option[value='product_effectiveprice_cents desc']"));
		
		WebElement.sendKeys(" Price - High to Low");
		WebElement .sendKeys(Keys.ENTER);
		c.findElement(By.cssSelector("img[src='https://imagescdn.pantaloons.com/img/app/product/8/873770-10420630.jpg?q=75&auto=format&w=250&h=400?q=75&auto=format&w=250&h=400']")).click();
	
	}

}
