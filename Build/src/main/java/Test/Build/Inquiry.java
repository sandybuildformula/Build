package Test.Build;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.By.ByXPath;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Inquiry {
	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Support QA\\Desktop\\Project - Automation\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		
		int i = 1;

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
		
		driver.findElement(By.xpath("/html/body/div[2]/main/div[2]/div[2]/div[3]/a")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("/html/body/header/aside/div/div/div[2]/div/nav/ul/li[2]/a/div")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("/html/body/div[2]/div[1]/div[2]/button[2]")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[@id=\"first_name\"]")).sendKeys("Ketan");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[@id=\"last_name\"]")).sendKeys("Shah");
		Thread.sleep(2000);
		
		// Generate a unique value using timestamp
		String timestamp = String.valueOf(System.currentTimeMillis());

		// Unique email
		String uniqueEmail = "Ketan" + timestamp + "@mail.com";
		driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys(uniqueEmail);
		Thread.sleep(2000);

		// Unique phone number (last 10 digits, starting with 9)
		String uniquePhone = "9" + timestamp.substring(timestamp.length() - 9); // ensures 10-digit number
		driver.findElement(By.xpath("//*[@id=\"phone\"]")).sendKeys(uniquePhone);
		Thread.sleep(2000);

		
//		driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys("Ketan" + System.currentTimeMillis() + "@mail.com");
//		Thread.sleep(2000);
//		
//		driver.findElement(By.xpath("//*[@id=\"phone\"]")).sendKeys("91234" + String.format("%05d", i));
//		Thread.sleep(2000);
//		
		WebElement inquiry_for = driver.findElement(By.id("inquiry_for"));

        // Use JavascriptExecutor to scroll to the element
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);",inquiry_for);
		
     // 1. Click the combo box input to open the dropdown
     		WebElement dropdownInput = driver.findElement(By.xpath("//*[@id=\"inquiry_for\"]/div/div/span/span[1]/span"));
     		dropdownInput.click();
      
     		// 2. Wait for the option to appear and click it
     		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
     		WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/span/span/span/ul/li[1]")));
     		option.click();
      
     		driver.findElement(By.xpath("//*[@id=\"form_save_btn\"]")).click();
     		Thread.sleep(2000);
//		
//     		driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys("mihirparikh@buildformula.com");
//    		Thread.sleep(1000);
//    		
//    		driver.findElement(By.xpath("/html/body/div/main/div/div[2]/form/div/button")).click();
//    		Thread.sleep(1000);
//    		
//    		driver.findElement(By.xpath("//*[@id=\"pass\"]")).sendKeys("Mihir@123");
//    		Thread.sleep(1000);
    		
//    		driver.findElement(By.xpath("/html/body/div/main/div/div[2]/form/div/button")).click();
//    		Thread.sleep(1000);
    		
//    		driver.findElement(By.xpath("//*[@id=\"organization_listing\"]/div[1]/div[1]/div/a/h6")).click();
//    		Thread.sleep(1000);
//    		
//    		driver.findElement(By.xpath("//*[@id=\"nav-Developer\"]/div/div[3]/div/div/div[2]/a/div")).click();
//    		Thread.sleep(1000);
//    		
//    		driver.findElement(By.xpath("/html/body/div[2]/main/div[2]/div[2]/div[3]/a")).click();
//    		Thread.sleep(1000);
//    		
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
    		 
//    		 WebElement checkbox = driver.findElement(By.id("site_visit_status2"));
//    		 if (!checkbox.isSelected()) {
//    		     checkbox.click();
//    		 }
//    		
//    		 while (true) {
//    	            String monthYear = driver.findElement(By.xpath("//div[contains(@class,'calendar')]/div[1]")).getText();
//    	            if (monthYear.contains("April") && monthYear.contains("2025")) {
//    	                break;
//    	            } else {
//    	                // Adjust based on your picker’s structure
//    	                driver.findElement(By.xpath("//button[@aria-label='Next month']")).click(); // Adjust if needed
//    	            }
//    	        }
    		// 1. Click checkbox using JavaScript if it's not selected
    		 WebElement checkbox = driver.findElement(By.id("site_visit_status2"));
    		 if (!checkbox.isSelected()) {
    		     JavascriptExecutor js1 = (JavascriptExecutor) driver;
    		     js1.executeScript("arguments[0].click();", checkbox);  // More reliable for custom checkboxes
    		 }

    		 // 2. Select April 2025 in a date picker
    		 WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));

    		// 1. Click the calendar icon to open the date picker
    		 WebElement calendarIcon = wait1.until(ExpectedConditions.elementToBeClickable(
    		     By.xpath("//input[@id='yourDateInputId']/following-sibling::button") // Adjust this XPath if needed
    		 ));
    		 calendarIcon.click(); // open the calendar

    		 // 2. Navigate to the correct month and year
    		 while (true) {
    		     WebElement calendarHeader = wait1.until(ExpectedConditions.visibilityOfElementLocated(
    		         By.xpath("//div[contains(@class,'calendar') or contains(@class,'datepicker')]//div[1]") // Adjust XPath as per actual HTML
    		     ));

    		     String monthYear = calendarHeader.getText();
    		     System.out.println("Current Calendar: " + monthYear); // Debug log

    		     if (monthYear.contains("April") && monthYear.contains("2025")) {
    		         break;
    		     } else {
    		         WebElement nextButton = driver.findElement(By.xpath("//button[@aria-label='Next month']"));
    		         nextButton.click();
    		         Thread.sleep(500); // Let the UI update
    		     }
    		 }

    		 }

    		
    	}

	
	



