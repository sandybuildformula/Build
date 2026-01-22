package Test.Build;

import java.awt.RenderingHints.Key;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.github.dockerjava.api.model.Driver;

public class FollowUp {
	@SuppressWarnings("null")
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
		
		driver.findElement(By.xpath("/html/body/div[2]/main/div[2]/div[2]/div[3]/a")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//*[contains(text(), 'Follow Up Task')]")).click();
		 Thread.sleep(1000);
		
		 driver.findElement(By.xpath("//*[@id=\"main-content\"]/section/div[1]/div/div[3]/button")).click();
		 Thread.sleep(1000);
		 
		 driver.findElement(By.id("select2-followup_title-container")).click();
		 
		WebElement folloW =  driver.findElement(By.xpath("/html/body/span/span/span[1]/input"));
		folloW.sendKeys("Follow up");
		folloW.sendKeys(Keys.ENTER);
		 Thread.sleep(1000);
		 
		
	
		 WebElement folloW1 =  driver.findElement(By.xpath("//*[@id=\"exsidebar\"]/div[2]/div[2]/div[2]/span/span[1]/span/span/input"));
		 folloW1.sendKeys("ketan");
		 folloW1.sendKeys(Keys.ENTER);
		 Thread.sleep(1000);
		 
		 WebElement checkbox = driver.findElement(By.id("site_visit_status2"));
		 if (!checkbox.isSelected()) {
		     checkbox.click();
		 }
		
		 while (true) {
	            String monthYear = driver.findElement(By.xpath("//div[contains(@class,'calendar')]/div[1]")).getText();
	            if (monthYear.contains("April") && monthYear.contains("2025")) {
	                break;
	            } else {
	                // Adjust based on your picker’s structure
	                driver.findElement(By.xpath("//button[@aria-label='Next month']")).click(); // Adjust if needed
	            }
	        }
		
		
	}

}
