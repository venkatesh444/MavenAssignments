package Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Bank_Assignment1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://parabank.parasoft.com/parabank/index.htm");
		Thread.sleep(2000);
		String title=driver.getTitle();
		System.out.println(title);
		
		String cap=driver.findElement(By.className("caption")).getText();
		System.out.println(cap);

		driver.findElement(By.name("username")).sendKeys("");
		driver.findElement(By.name("password")).sendKeys("");
		driver.findElement(By.xpath("//input[@value='Log In']")).click();
		//Thread.sleep(5000);
		
		String error=driver.findElement(By.className("error")).getText();
		System.out.println(error);
		
		
		driver.findElement(By.linkText("Admin Page")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.id("accessMode1")).click();
		
		WebElement loan=driver.findElement(By.xpath("//b[text()='Loan Provider:']"));
		
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", loan);
		
		driver.findElement(By.xpath("//input[@value='Submit']")).click();
		
		String message=driver.findElement(By.xpath("//b[text()='Settings saved successfully.']")).getText();
		System.out.println(message);
		
		driver.findElement(By.linkText("Services")).click();
		WebElement tab=driver.findElement(By.xpath("//span[text()='Bookstore services:']"));
		js.executeScript("arguments[0].scrollIntoView(true);", tab);
		System.out.println(tab.getText());
		
		List<WebElement> head=driver.findElements(By.xpath("//table[2]//tr[1]"));
		for(WebElement he:head) {
			System.out.println(he.getText());
		}
		
		System.out.println("-----------------------");
		List<WebElement> rows=driver.findElements(By.xpath("//table[2]//tr"));
		int rowcount=rows.size();
		System.out.println(rowcount);
		
		List<WebElement> cols=driver.findElements(By.xpath("//table[2]//tr//td"));
		int colcount=cols.size();
		System.out.println(colcount);
		
		for(WebElement r:rows) {
			for(WebElement co:cols) {
				System.out.println(co.getText());
			}
		}
		
		driver.close();
	}

}
