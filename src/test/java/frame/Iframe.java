package frame;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Iframe {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Frames.html");

		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[text()='Iframe with in an Iframe']")).click();

		WebElement  nestediframe= driver.findElement(By.xpath("//iframe[@src=\"MultipleFrames.html\"]"));

		driver.switchTo().frame(nestediframe);
		Thread.sleep(500);
		driver.switchTo().frame(0);
		
		Thread.sleep(500);
		
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("vinay");
		Thread.sleep(500);
		driver.quit();
	}

}
