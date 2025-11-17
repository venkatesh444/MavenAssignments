package Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Form_Assignment2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://demoqa.com/automation-practice-form");
		Thread.sleep(2000);
		
		driver.findElement(By.id("firstName")).sendKeys("venkatesh");
		driver.findElement(By.id("lastName")).sendKeys("loya");
		driver.findElement(By.id("userEmail")).sendKeys("venkatesh@gmail.com");
		
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 500);");
		WebElement radio=driver.findElement(By.id("gender-radio-1"));
		js.executeScript("arguments[0].click();", radio);
		driver.findElement(By.id("userNumber")).sendKeys("9949568488");
		driver.findElement(By.id("dateOfBirthInput")).click();
		//driver.findElement(By.className("react-datepicker__year")).click();
		WebElement year=driver.findElement(By.xpath("//select[@class='react-datepicker__year-select']"));
		Select select = new Select(year);
		select.selectByContainsVisibleText("1991");
		
		WebElement month=driver.findElement(By.xpath("//select[@class='react-datepicker__month-select']"));
		Select selectmon=new Select(month);
		selectmon.selectByContainsVisibleText("February");
		
		WebElement date=driver.findElement(By.xpath("//div[@aria-label='Choose Thursday, February 14th, 1991']"));
		date.click();
		
		driver.findElement(By.xpath("//label[normalize-space()='Sports']")).click();
		String path="C:\\Users\\LOYA's\\Downloads\\checklist.jpg";
		driver.findElement(By.id("uploadPicture")).sendKeys(path);
		
		WebElement sub=driver.findElement(By.xpath("//button[@id='submit']"));
		js.executeScript("arguments[0].click();", sub);
		
		String mess=driver.findElement(By.xpath("//div[@class='modal-header']")).getText();
		System.out.println(mess);
		
		driver.close();
		
	}

}
