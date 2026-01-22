package Test.Build;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ForgotPassword {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Support QA\\Desktop\\Project - Automation\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.get("https://builder-staging.nineformula.com/");//only CSSAttribute
		driver.manage().window().maximize();
   
		Thread.sleep(2000);	
		
		driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys("sandip+515151@buildformula.com");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("/html/body/div/main/div/div[2]/form/div/button")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("/html/body/div/main/div/div[2]/form/div/div/div[2]/a")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys("sandip+515151@buildformula.com");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("/html/body/section/div/div/div/div[3]/form/p/a")).click();
		Thread.sleep(2000);
		
		
		
		driver.findElement(By.xpath("/html/body/section/div/div/div/div[3]/form/div[2]/button")).click();
		Thread.sleep(2000);
		
		
		
		
		
	}
}
