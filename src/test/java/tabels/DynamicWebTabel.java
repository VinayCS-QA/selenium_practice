package tabels;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicWebTabel {

	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
	List<WebElement> rows=	driver.findElements(By.xpath("//table[@id='taskTable']//tbody//tr"));
	
	System.out.println("no of rows : "+rows.size());
	
	for(int r=1;r<=rows.size();r++)
	{
	WebElement name=	driver.findElement(By.xpath("//table[@id='taskTable']//tbody//tr["+r+"]//td[1]"));
		if(name.equals("System"))
		{
		String network=	driver.findElement(By.xpath("//td[normalize-space()='System']//following-sibling::*[contains(text(),'Mbps')]")).getText();
		
	    String value =	driver.findElement(By.xpath("//strong[@class='chrome-network']")).getText();
	    
	    if(network.contains(value))
	    {
	    	System.out.println("equal");
	    }
	    else
	    {
	    	System.out.println("not equal");
	    }
	    break;
		}
	}
	
	
	driver.quit();
	}
}
