package windowHandels;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handlebrowsers {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
		
		Set<String> windowIDS = driver.getWindowHandles();
		
		List<String> windowlist = new ArrayList<>(windowIDS);
		
		for(String  winid:windowlist)
		{
		String tittle=	driver.switchTo().window(winid).getTitle();
		String url=driver.switchTo().window(winid).getCurrentUrl();
		
		System.out.println(tittle);
		System.out.println(url);
		
		if(tittle.equals("OrangeHRM"))
		{
			driver.close();
		}
		
		}
		
		Thread.sleep(100);
		driver.quit();
	
	}

}
