package actionclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClick
{

	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/#");
		driver.manage().window().maximize();
		WebElement filed1=driver.findElement(By.xpath("//input[@id='field1']"));
		WebElement field2=driver.findElement(By.xpath("//input[@id='field2']"));
		WebElement btn=driver.findElement(By.xpath("//button[text()='Copy Text']"));
		filed1.clear();
		filed1.sendKeys("hello my name is vinay");
		
		Actions act= new Actions(driver);
		
		act.doubleClick(btn).perform();
		

	}

}
