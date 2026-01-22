package Test.Build;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Contractor {
	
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
		
		driver.findElement(By.xpath("//*[@id=\"main-content\"]/div[2]/div[2]/div[12]/a")).click();
		Thread.sleep(1000);
		

		driver.findElement(By.xpath("//*[@id=\"editablemode\"]/button")).click();
		Thread.sleep(1000);
		
//		driver.findElement(By.xpath("//*[@id=\"newcontractorform\"]/div[2]/div/div[2]/div[2]/div[1]/div[1]/div/input")).sendKeys("DK Infra");
//		Thread.sleep(1000);
//
//		driver.findElement(By.xpath("//*[@id=\"newcontractorform\"]/div[2]/div/div[2]/div[2]/div[1]/div[2]/div/input")).sendKeys("dkinfra@yahoo.com");
//		Thread.sleep(1000);
//
//		driver.findElement(By.xpath("//*[@id=\"newcontractorform\"]/div[2]/div/div[2]/div[2]/div[2]/div/div/textarea")).sendKeys("B-211,dev apartment,gota");
//        Thread.sleep(1000);
//        
//        driver.findElement(By.xpath("//*[@id=\"newcontractorform\"]/div[2]/div/div[2]/div[2]/div[3]/div[1]/div/input")).sendKeys("FGHJK8754U");
//        Thread.sleep(1000);
//        
//        driver.findElement(By.xpath("//*[@id=\"newcontractorform\"]/div[2]/div/div[2]/div[2]/div[3]/div[2]/div/input")).sendKeys("23AAACC1206D2ZN");
//        Thread.sleep(1000);
//
//        driver.findElement(By.xpath("//*[@id=\"newcontractorform\"]/div[2]/div/div[2]/div[2]/div[4]/div[1]/div/input")).sendKeys("Sandip Patel");
//        Thread.sleep(1000);
//        
//        driver.findElement(By.xpath("//*[@id=\"newcontractorform\"]/div[2]/div/div[2]/div[2]/div[4]/div[2]/div/input")).sendKeys("sandypatel@yahoo.com");
//        Thread.sleep(1000);
//        
//        driver.findElement(By.xpath("//*[@id=\"newcontractorform\"]/div[2]/div/div[2]/div[2]/div[4]/div[3]/div/input")).sendKeys("8596748596");
//        Thread.sleep(1000);
//        
//        driver.findElement(By.xpath("//*[@id=\"newcontractorform\"]/div[2]/div/div[3]/button[2]")).click();
//        Thread.sleep(1000);
	// Same name +1 multiple Etnry 
//		for (int i = 1; i <= 10; i++) {
//		    driver.findElement(By.xpath("//*[@id=\"newcontractorform\"]/div[2]/div/div[2]/div[2]/div[1]/div[1]/div/input"))
//		          .sendKeys("DK Infra " + i);
//		    Thread.sleep(500);
//
//		    driver.findElement(By.xpath("//*[@id=\"newcontractorform\"]/div[2]/div/div[2]/div[2]/div[1]/div[2]/div/input"))
//		          .sendKeys("dkinfra" + i + "@yahoo.com");
//		    Thread.sleep(500);
//
//		    driver.findElement(By.xpath("//*[@id=\"newcontractorform\"]/div[2]/div/div[2]/div[2]/div[2]/div/div/textarea"))
//		          .sendKeys("B-211, Dev Apartment, Gota");
//		    Thread.sleep(500);
//
//		    driver.findElement(By.xpath("//*[@id=\"newcontractorform\"]/div[2]/div/div[2]/div[2]/div[3]/div[1]/div/input"))
//		          .sendKeys("PANIM" + String.format("%04d", i) + "U"); // e.g., PAN00001U
//		    Thread.sleep(500);
//
//		    driver.findElement(By.xpath("//*[@id=\"newcontractorform\"]/div[2]/div/div[2]/div[2]/div[3]/div[2]/div/input"))
//		          .sendKeys("23AAACC" + String.format("%04d", i) + "D2ZN"); // unique GST
//		    Thread.sleep(500);
//
//		    driver.findElement(By.xpath("//*[@id=\"newcontractorform\"]/div[2]/div/div[2]/div[2]/div[4]/div[1]/div/input"))
//		          .sendKeys("Sandip Patel " + i);
//		    Thread.sleep(500);
//
//		    driver.findElement(By.xpath("//*[@id=\"newcontractorform\"]/div[2]/div/div[2]/div[2]/div[4]/div[2]/div/input"))
//		          .sendKeys("sandypatel" + i + "@yahoo.com");
//		    Thread.sleep(500);
//
//		    driver.findElement(By.xpath("//*[@id=\"newcontractorform\"]/div[2]/div/div[2]/div[2]/div[4]/div[3]/div/input"))
//		          .sendKeys("8596748" + String.format("%03d", 100 + i)); // 8596748101, 102, ...
//		    Thread.sleep(500);
//
//		    driver.findElement(By.xpath("//*[@id=\"newcontractorform\"]/div[2]/div/div[3]/button[2]")).click();
//		    Thread.sleep(1500); // Allow form submission
//		    
//		    driver.findElement(By.xpath("//*[@id=\"editablemode\"]/button")).click();
//			Thread.sleep(1000);

		    // Optional: Wait for form reset or reload if required before next iteration
		    // You can also refresh or click "Add Contractor" again here if needed
//		}
		String[] companyNames = {
			    "DK Infra", "SK Constructions", "Urban BuildCo", "Green Estates",
			    "BlueStone Infra", "Vertex Builders", "Skyline Ventures", "Prime Infra",
			    "NextGen Structures", "Solid Foundations"
			};

			String[] contractorNames = {
			    "Sandip Patel", "Amit Shah", "Ravi Mehta", "Neha Joshi",
			    "Karan Desai", "Deepak Verma", "Rina Shah", "Nilesh Solanki",
			    "Divya Trivedi", "Mehul Kapadia"
			};

			for (int i = 1; i < 10; i++) {

			    driver.findElement(By.xpath("//*[@id=\"newcontractorform\"]/div[2]/div/div[2]/div[2]/div[1]/div[1]/div/input"))
			          .sendKeys(companyNames[i]);
			    Thread.sleep(500);

			    driver.findElement(By.xpath("//*[@id=\"newcontractorform\"]/div[2]/div/div[2]/div[2]/div[1]/div[2]/div/input"))
			          .sendKeys(companyNames[i].toLowerCase().replace(" ", "") + "@gmail.com");
			    Thread.sleep(500);

			    driver.findElement(By.xpath("//*[@id=\"newcontractorform\"]/div[2]/div/div[2]/div[2]/div[2]/div/div/textarea"))
			          .sendKeys("B-211, Dev Apartment, Gota");
			    Thread.sleep(500);

			    driver.findElement(By.xpath("//*[@id=\"newcontractorform\"]/div[2]/div/div[2]/div[2]/div[3]/div[1]/div/input"))
                   .sendKeys("PANIM" + String.format("%04d", i) + "U"); // e.g., PAN00001U
	                Thread.sleep(500);

	                driver.findElement(By.xpath("//*[@id=\"newcontractorform\"]/div[2]/div/div[2]/div[2]/div[3]/div[2]/div/input"))
			          .sendKeys("23AAACC" + String.format("%04d", i) + "D2Z1"); // unique GST
			    Thread.sleep(500);
			    driver.findElement(By.xpath("//*[@id=\"newcontractorform\"]/div[2]/div/div[2]/div[2]/div[4]/div[1]/div/input"))
			          .sendKeys(contractorNames[i]);
			    Thread.sleep(500);

			    driver.findElement(By.xpath("//*[@id=\"newcontractorform\"]/div[2]/div/div[2]/div[2]/div[4]/div[2]/div/input"))
			          .sendKeys(contractorNames[i].toLowerCase().replace(" ", "") + "@yahoo.com");
			    Thread.sleep(500);

			    driver.findElement(By.xpath("//*[@id=\"newcontractorform\"]/div[2]/div/div[2]/div[2]/div[4]/div[3]/div/input"))
			          .sendKeys("9876543" + String.format("%03d", 100 + i)); // Unique phone number
			    Thread.sleep(500);

			  driver.findElement(By.xpath("//*[@id=\"newcontractorform\"]/div[2]/div/div[3]/button[2]")).click();
			  Thread.sleep(5000);

				
			    
			}


}

}
