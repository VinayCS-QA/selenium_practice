package alerts;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AlertusingExplicit {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(10));

		driver.get("https://demo.automationtesting.in/Alerts.html");
		driver.manage().window().maximize();
        
		driver.findElement(By.xpath("//*[@class='btn btn-danger']")).click();

		Thread.sleep(100);
		Alert myalert = mywait.until(ExpectedConditions.alertIsPresent());
		Thread.sleep(500);
		myalert.accept();
		Thread.sleep(100);
		//driver.close();
		driver.quit();
		
	}

}
