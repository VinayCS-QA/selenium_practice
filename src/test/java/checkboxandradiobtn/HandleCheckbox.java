package checkboxandradiobtn;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleCheckbox {

	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		driver.manage().window().maximize();
		
	List<WebElement> checkboxes =	driver.findElements(By.xpath("//*[@class='form-check-input' and @type='checkbox']"));
     
	//click all the checkbox
//	for(WebElement cb:checkboxes)
//	{
//		
//		cb.click();
//		
//	}
//	
	//last 4 checkbox
//	for(int i=3;i<checkboxes.size();i++)
//	{
//		checkboxes.get(i).click();
//	}
//	
	//first 3 checkbox
//	for(int i=0;i<3;i++)
//	{
//		checkboxes.get(i).click();
//	}
	
	//select perticular checkbox
	
	for(int i=0;i<checkboxes.size();i++)
	{
		if(i==1||i==3||i==5)
		{
			checkboxes.get(i).click();
		}
	}
	driver.quit();
	}

}
