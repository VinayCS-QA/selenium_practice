package actionclass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHover {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
		driver.get("https://testautomationpractice.blogspot.com/");
		
		driver.manage().window().maximize();
		
	WebElement pointme=	driver.findElement(By.xpath("//button[@class='dropbtn']"));
	
	WebElement mobile=driver.findElement(By.xpath("//div[@class='dropdown-content']//a[text()='Mobiles']"));

	//WebElement laptop=driver.findElement(By.xpath("//div[@class='dropdown-content']//a[text()='Laptops']"));
	
	Actions act = new Actions(driver);
	
	Thread.sleep(2000);
	act.moveToElement(pointme).moveToElement(mobile).click().build().perform();
	
	driver.quit();
	
	}
}