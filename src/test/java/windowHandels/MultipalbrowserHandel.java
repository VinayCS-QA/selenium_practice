package windowHandels;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipalbrowserHandel {

	// Task
	// Link: https://testautomationpractice.blogspot.com/
	// provide some string in search box
	// count no of links
	// click on each links
	// get windowID's of links of each webpage
	// close any specific browser page

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();

		driver.findElement(By.xpath("//*[@class='wikipedia-search-input']")).sendKeys("selenium");
		driver.findElement(By.xpath("//*[@class='wikipedia-search-button']")).click();

		List<WebElement> searchlinks = driver.findElements(By.xpath("//*[@class='wikipedia-search-results']//div/a"));

		System.out.println("total no of links:" + searchlinks.size());

		for (WebElement link : searchlinks) {
			System.out.println(link.getText());
			link.click();
		}

		System.out.println("Switching to each links");
		Set<String> windowIds = driver.getWindowHandles();

		for (String winid : windowIds) {
			String tittle = driver.switchTo().window(winid).getTitle();
			System.out.println(tittle);
			if(tittle.equals("Selenium dioxide - Wikipedia"))
			{
				driver.close();
			}
			
		}

	}

}
