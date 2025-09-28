package checkboxandradiobtn;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Radiobtn {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
	WebElement male=	driver.findElement(By.xpath("//*[text()='Male']"));
	male.click();
	
	Thread.sleep(100);
	

		
//	WebElement female=	driver.findElement(By.xpath("//*[text()='Female']"));
//	female.click();
driver.quit();
	}

}
