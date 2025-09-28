package actionclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		driver.get("https://testautomationpractice.blogspot.com/#");
		driver.manage().window().maximize();

		WebElement dragable = driver.findElement(By.xpath("//*[@id='draggable']"));
		WebElement dropable = driver.findElement(By.xpath("//*[@id='droppable']"));
		
		Actions act= new Actions(driver);
		
		act.dragAndDrop(dragable, dropable).perform();
		Thread.sleep(2000);

		driver.quit();
	}

}
