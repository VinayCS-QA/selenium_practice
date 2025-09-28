package dropdowns;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown1 {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
	    WebElement countrydrp =	driver.findElement(By.xpath("//select[@id='country']"));
		
	    Select cntrydrp = new Select(countrydrp);
	    
	//List<WebElement> elementcount =   cntrydrp.getOptions();
	//System.out.println(elementcount.size());
//	
//	WebElement firstoption= cntrydrp.getFirstSelectedOption();
//	System.out.println(firstoption.getText());
	
	List<WebElement> listofoption = cntrydrp.getOptions();
	for(WebElement alloption:listofoption) {
		System.out.println(alloption.getText());
	}
	
	   // cntrydrp.selectByValue("canada");
	    //cntrydrp.selectByVisibleText("United States");
	    //cntrydrp.selectByIndex(0);
//	    cntrydrp.selectByContainsVisibleText("United Kingdom");
	    
	    
	    driver.quit();
	    
	}

}
