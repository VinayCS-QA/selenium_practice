package tabels;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTabel {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));

		driver.get("https://testautomationpractice.blogspot.com/");

		driver.manage().window().maximize();

		// int row=driver.findElements(By.tagName("tr")).size();
		// System.out.println(row);

		// no of rows
		int rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
		System.out.println(rows);
		// no of colums
		int cols = driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
		System.out.println(cols);
		// print specific
//		String bookname = driver.findElement(By.xpath("//table[@name='BookTable']//tr[3]//td[1]")).getText();
//        System.out.println(bookname);
//        
//        String author = driver.findElement(By.xpath("//table[@name='BookTable']//tr[3]//td[2]")).getText();
//		System.out.println(author);

		// reading all the values from tabel
//		
//		for(int r=2;r<=rows;r++)
//		{
//			for(int c=1;c<=cols;c++)
//			{
//		String value=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
//		System.out.println(value +"\t");
//			}
//		System.out.println();	
//		}

		// print bookname and subject whose author is amit

//		for (int r = 2; r <= rows; r++) {
//			String Authorname = driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + r + "]//td[2]"))
//					.getText();
//			if(Authorname.equals("Amit"))
//			{
//			String bookname	=driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + r + "]//td[1]")).getText();
//			System.out.println(bookname+"\t"+Authorname);
//			}
//			if(Authorname.endsWith("Amit"))
//			{
//			String subject =driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + r + "]//td[3]")).getText();
//			System.out.println(subject+"\t"+" "+ Authorname);
//			}
//		}
		
		// find total prize of all the books
		int total=0;
		for(int r=2;r<=rows;r++)
		{
		String prize =	driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + r + "]//td[4]")).getText();
		total=total+Integer.parseInt(prize);
		}
		System.out.println(total);
		driver.quit();
	}

}
