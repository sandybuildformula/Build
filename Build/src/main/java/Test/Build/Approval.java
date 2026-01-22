package Test.Build;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Approval {
	
	public static void main(String[] args) throws InterruptedException {
		
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Support QA\\Desktop\\Project - Automation\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.get("https://builder-staging.nineformula.com/");//only CSSAttribute
		driver.manage().window().maximize();
   
		Thread.sleep(1000);		
		
		
		driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys("mihirparikh@buildformula.com");
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("/html/body/div/main/div/div[2]/form/div/button")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//*[@id=\"pass\"]")).sendKeys("Mihir@123");
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("/html/body/div/main/div/div[2]/form/div/button")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//*[@id=\"organization_listing\"]/div[1]/div[1]/div/a/h6")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//*[@id=\"nav-Developer\"]/div/div[3]/div/div/div[2]/a/div")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//*[@id=\"main-content\"]/div[2]/div[2]/div[3]/a")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("/html/body/header/aside/div/div/div[2]/div/nav/ul/li[5]/a")).click();
		Thread.sleep(1000);
		
		
		driver.findElement(By.xpath("//*[@id=\"main-content\"]/div/div[2]/a/button")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//*[@id=\"title\"]")).sendKeys("Door color Changed");
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//*[@id=\"save_approval\"]/div[3]/div/textarea")).sendKeys("Door color Changed  Reuest For Admin Approval");
		Thread.sleep(1000);
		
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		 
		// ✅ Fill in the Date (format: yyyy-MM-dd, required by HTML5 date input)
		WebElement dateField = wait1.until(ExpectedConditions.elementToBeClickable(By.name("due_date")));
		dateField.clear();
		dateField.sendKeys("05-06-2025");  // Example: 5th June 2025
		
		
		new Select(driver.findElement(By.name("approver_id"))).selectByIndex(1);
		
//		// 📌 Replace with the actual path of your local image
//		String filePath = "C:\\Users\\Support QA\\Desktop\\images (2).png";
//
//		// ✅ Upload the file (works even if input is hidden)
//
//		// Locate file input element using JS if it's hidden
//		WebElement uploadInput = driver.findElement(By.id("bankloanfileuploadpre"));
//
//		// Make the hidden input visible via JavaScript
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("arguments[0].style.display = 'block'; arguments[0].style.opacity = 1;", uploadInput);
//
//		// Upload file
//		uploadInput.sendKeys(filePath);
//
//		Thread.sleep(2000); // Optional wait to ensure upload triggers
		
	
	
		
		
	
}

	
	
		
		
	}