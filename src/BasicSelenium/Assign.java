package BasicSelenium;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
public class Assign {
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver c=new ChromeDriver();
		Thread.sleep(2000);
		c.manage().window().maximize();
		Thread.sleep(2000);
		c.get("https://www.pantaloons.com/");
		Thread.sleep(2000);
		c.findElement(By.cssSelector("[placeholder='Search for products and more...']")).sendKeys("wallet"+Keys.ENTER);
		Thread.sleep(2000);
		c.findElement(By.cssSelector("option[value='product_effectiveprice_cents desc']")).click();
		Thread.sleep(2000);
		c.findElement(By.xpath("//p[contains(text(),'Gender')]")).click();
		Thread.sleep(2000);
		c.findElement(By.xpath("//div[contains(text(),'Men')]")).click();
		Thread.sleep(2000);
		c.findElement(By.xpath("(//div[@class='PlpWeb_product-brand__1Hs5D'])[1]")).click();
		Thread.sleep(2000);
		c.findElement(By.xpath("//span[contains(text(),'Onesize')]")).click();
		Thread.sleep(2000);
		c.findElement(By.className("Quantity_plus__2gUw9")).click();
		Thread.sleep(2000);
		c.findElement(By.className("Quantity_plus__2gUw9")).click();
		Thread.sleep(2000);
		c.findElement(By.className("Quantity_plus__2gUw9")).click();
		Thread.sleep(2000);
		c.findElement(By.className("Quantity_plus__2gUw9")).click();
		Thread.sleep(2000);
		c.findElement(By.xpath("//span[contains(text(),'ADD TO BAG')]")).click();
	}
}