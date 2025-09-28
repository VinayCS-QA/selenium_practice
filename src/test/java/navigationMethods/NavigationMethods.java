package navigationMethods;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationMethods {

	public static void main(String[] args) throws MalformedURLException 
	{
		WebDriver driver = new ChromeDriver();
		
		//driver.get("https://demo.nopcommerce.com/");
		
		URL myurl1 = new URL("https://demo.nopcommerce.com/");
		URL myurl2 = new URL("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.navigate().to(myurl1);
		driver.navigate().to(myurl2);		
		//driver.navigate().to("https://demo.nopcommerce.com/");
		//driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.manage().window().maximize();
		
		driver.navigate().back();
		System.out.println(driver.getCurrentUrl());
		
		driver.navigate().forward();
		System.out.println(driver.getCurrentUrl());
		
		driver.navigate().refresh();
		driver.quit();
	}

}