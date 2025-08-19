package BesicWebDriver;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebD {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver c=new ChromeDriver();
		
//		c.manage().window().maximize();
		
		c.get("https://www.flipkart.com/");
		
//		c.manage().window().maximize();
//		c.manage().window().minimize();
//		c.manage().window().fullscreen();
		
//		Dimension wh = c.manage().window().getSize();
////		Dimension ws = c.manage().window().setSize();
//		
//		System.out.println(wh.getHeight());
//		System.out.println(wh.getWidth());
//		
//		System.out.println(wh);
		
//			Dimension   d=new 	Dimension (1000, 600);
//		c.manage().window().setSize(d);
		
		
//		to get default x,y position 
		
		Point b=c.manage().window().getPosition();
		
//		System.out.println(b);
		
//		System.out.println(b.getX());
//		System.out.println(b.getY());
		
		
//		to set the position x , y axis
		
		
		Point p=new Point(800, 500);
		c.manage().window().setPosition(p);
	}

}
