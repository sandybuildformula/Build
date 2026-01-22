package Test.Build;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SignUp {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Support QA\\Desktop\\Project - Automation\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.get("https://builder-staging.nineformula.com/");//only CSSAttribute
		driver.manage().window().maximize();
   
		Thread.sleep(2000);		
		
		driver.findElement(By.xpath("/html/body/div/main/div/div[2]/div/div/a")).click();
		Thread.sleep(2000);
		
		
		driver.findElement(By.xpath("//*[@id=\"fname\"]")).sendKeys("sandip");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[@id=\"lname\"]")).sendKeys("patel");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys("sandip+515151@buildformula.com");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[@id=\"phone\"]")).sendKeys("9586275209");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[@id=\"newPassword\"]")).sendKeys("Sandip@1234");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[@id=\"confirm_password\"]")).sendKeys("Sandip@1234");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("/html/body/section/div/div/div/div[3]/form/label/span")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[@id=\"registerbtn\"]")).click();
		Thread.sleep(2000);
		
		
		
	}
}
