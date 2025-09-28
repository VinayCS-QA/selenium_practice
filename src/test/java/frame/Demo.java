package frame;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Frames.html");

		driver.manage().window().maximize();

		WebElement singleframe = driver.findElement(By.xpath("//*[@id=\"singleframe\"]"));

		driver.switchTo().frame(singleframe);
		
		driver.findElement(By.xpath("//input[@type=\"text\"]")).sendKeys("vinay");
		
		driver.quit();
	}
}
