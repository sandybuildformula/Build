package Test.Build;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login {
	public static void main(String[] args) throws InterruptedException {
		
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Support QA\\Desktop\\Project - Automation\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.get("https://builder-staging.nineformula.com/");//only CSSAttribute
		driver.manage().window().maximize();

		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys("mihirparikh@buildformula.com");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("/html/body/div/main/div/div[2]/form/div/button")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[@id=\"pass\"]")).sendKeys("Mihir@123");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("/html/body/div/main/div/div[2]/form/div/button")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[@id=\"organization_listing\"]/div[1]/div[1]/div/a/h6")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[@id=\"nav-Developer\"]/div/div[3]/div/div/div[2]/a/div")).click();
		Thread.sleep(2000);
		
		
		
        
		driver.close();
 
	}

}
