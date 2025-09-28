package waits;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(25));

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		driver.manage().window().maximize();

		WebElement txtuser = mywait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='username']")));
		txtuser.sendKeys("Admin");

		WebElement password = mywait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='password']")));
		password.sendKeys("admin123");

		WebElement loginbtn = mywait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()=' Login ']")));
		loginbtn.click();
		
		driver.quit();

	}

}
