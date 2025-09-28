package alerts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Prgm1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		driver.manage().window().maximize();

		// normal ok button
//		driver.findElement(By.xpath("//*[@class='btn btn-danger']")).click();
//		Thread.sleep(200);
//		driver.switchTo().alert().accept();

		// ok and cancel button

//		driver.findElement(By.xpath("//*[text()='Alert with OK & Cancel ']")).click();
//		driver.findElement(By.xpath("//*[@class='btn btn-primary']")).click();
//		Thread.sleep(500);
//	    
		driver.switchTo().alert().accept();
//		driver.switchTo().alert().dismiss();

		// alert with textbox

		driver.findElement(By.xpath("//*[text()='Alert with Textbox ']")).click();

		driver.findElement(By.xpath("//*[@class='btn btn-info']")).click();

		Alert myalert = driver.switchTo().alert();
		System.out.println("Text msg on alert:" + myalert.getText());
        
//		myalert.sendKeys("hello alert");
//
//		myalert.accept();
//		
//		Thread.sleep(1000);
//		
//		String res = driver.findElement(By.xpath("//*[@id=\"demo1\"]")).getText();
//		System.out.println(res);

		driver.quit();

	}

}
