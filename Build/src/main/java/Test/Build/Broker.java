package Test.Build;

import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Broker {
	
	public static String generateMobileNumber() {
	    Random rand = new Random();
	    // Start with 7, 8, or 9 as per Indian mobile format
	    int firstDigit = 7 + rand.nextInt(3); // 7, 8, or 9
	    long restDigits = 100000000L + (long)(rand.nextDouble() * 899999999L); // Remaining 9 digits
	    return firstDigit + String.valueOf(restDigits).substring(0, 9); // Total 10 digits
	}

	
	
	public static String generatePAN() {
	    String letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
	    Random rand = new Random();

	    // First 5 letters
	    StringBuilder pan = new StringBuilder();
	    for (int i = 0; i < 5; i++) {
	        pan.append(letters.charAt(rand.nextInt(letters.length())));
	    }

	    // Next 4 digits
	    for (int i = 0; i < 4; i++) {
	        pan.append(rand.nextInt(10));
	    }

	    // Last letter
	    pan.append(letters.charAt(rand.nextInt(letters.length())));

	    return pan.toString();
	}
	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Support QA\\Desktop\\Project - Automation\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();
//	Multiple Company add Time 	
//		 String[][] companies = {
//		            {"BK Infra2", "DFVPP8854L", "28AAAAP0267H2ZN", "ABCVF875412YUI", "B-211, Dev Apartment - Sola", "384170"},
//		            {"RK Buildcon", "RKBCP1234K", "27BBBAP1111H1ZX", "RE1234ABCD4567", "C-502, Alpha Complex - Gota", "382481"},
//		            {"Shree Infra", "SHRIF5678L", "27CCCSP2222J2ZY", "RE5678EFGH8910", "A-101, Omega Enclave - Naranpura", "380013"},
//		            {"Vision Group", "VISGR8765P", "27DDDGP3333K3ZZ", "RE9101GHIJ1122", "D-404, Skyview Tower - Bopal", "380058"},
//		            {"Urban Edge", "URBED4321T", "27EEEUP4444L4ZX", "RE1122JKLM3344", "E-212, Sapphire Heights - Thaltej", "380059"},
//		            {"Blue Rock", "BLROC5432U", "27FFFGQ5555M5ZY", "RE3344MNOP5566", "F-109, Coral Residency - Ghatlodia", "380061"},
//		            {"Green Line", "GRLNE6543V", "27GGGHU6666N6ZX", "RE5566QRST7788", "G-303, Eco City - Chandkheda", "382424"},
//		            {"Star Build", "STBLD7654W", "27HHHJV7777P7ZZ", "RE7788UVWX9900", "H-117, Star Tower - Maninagar", "380008"},
//		            {"NextGen Dev", "NXGEN8765X", "27IIIKW8888Q8ZY", "RE9900YZAB1122", "I-405, Future Hub - Naroda", "382330"},
//		            {"Skyline Infra", "SKYIN9876Y", "27JJJRL9999R9ZX", "RE1133CDEF3344", "J-909, Skyline Residency - Isanpur", "382443"}
//		        };
//
		driver.get("https://builder-staging.nineformula.com/");//only CSSAttribute
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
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
		
		driver.findElement(By.xpath("/html/body/header/aside/div/div/div[2]/div/nav/ul/li[8]/a")).click();
		Thread.sleep(1000);
		
	
//Multiple Broker Company Added
//		for (String[] company : companies) {
//            driver.findElement(By.xpath("/html/body/div[2]/main/div[1]/div/a[1]")).click();
//            Thread.sleep(1000);
//
//            driver.findElement(By.id("company_name")).sendKeys(company[0]);
//            Thread.sleep(300);
//
//            driver.findElement(By.xpath("/html/body/div[2]/main/form/div[2]/div[1]/div/div[2]/div/input")).sendKeys(company[1]);
//            Thread.sleep(300);
//
//            driver.findElement(By.xpath("/html/body/div[2]/main/form/div[2]/div[1]/div/div[3]/div/input")).sendKeys(company[2]);
//            Thread.sleep(300);
//
//            driver.findElement(By.id("company_rera")).sendKeys(company[3]);
//            Thread.sleep(300);
//
//            driver.findElement(By.id("company_address")).sendKeys(company[4]);
//            Thread.sleep(300);
//
//            driver.findElement(By.id("company_pincode")).sendKeys(company[5]);
//            Thread.sleep(300);
//
//            driver.findElement(By.id("remarks")).sendKeys("New Broker Company Added by Sandip Patel");
//            Thread.sleep(300);
//
//            driver.findElement(By.id("submitBrokerCompanyFormBtn")).click();
//            Thread.sleep(3000); // Wait for form submission and page load
//            
//            driver.findElement(By.xpath("//*[@id=\"main-content\"]/div/div[1]/a")).click();
//            Thread.sleep(2000); // Wait for form submission and page load
//            
//            
//        }
//        driver.quit();
		driver.findElement(By.xpath("/html/body/div[2]/main/div[1]/div/a[1]")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//*[@id=\"company_name\"]")).sendKeys("DADA INFRA");
		Thread.sleep(2000);
		
		String panNumber = generatePAN(); // Generate unique PAN
		WebElement panElement= driver.findElement(By.id("company_pan"));
		panElement.click();
		panElement.sendKeys(panNumber);
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("/html/body/div[2]/main/form/div[2]/div[1]/div/div[3]/div/input")).sendKeys("27AAAAP0267H2ZN");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[@id=\"company_rera\"]")).sendKeys("ABCVF875402YUI");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[@id=\"company_address\"]")).sendKeys("B-211,Dev Apartment - Sola");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[@id=\"company_pincode\"]")).sendKeys("384170");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[@id=\"remarks\"]")).sendKeys("New Brker Company Added by sandip patel");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"submitBrokerCompanyFormBtn\"]")).click();
		Thread.sleep(5000);
		
		
		driver.findElement(By.xpath("//*[@id=\"nav-home\"]/div[2]/div[3]/div[1]/a/button")).click();
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//*[@id=\"first_name\"]")).sendKeys("Jaydeep Patel");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys("jaydeep88@yahoo.com");
		Thread.sleep(2000);
		
		String mobileNumber = generateMobileNumber();
		driver.findElement(By.xpath("//*[@id=\"phone\"]")).sendKeys(mobileNumber);
		Thread.sleep(2000);

		
		
		driver.findElement(By.xpath("//*[@id=\"phone2\"]")).sendKeys("6540654010");
		Thread.sleep(2000);
		
		// Assume driver is already initialized and on the correct page
		WebElement assigneeDropdown = driver.findElement(By.id("assignee_id"));

		// Initialize the Select object
		Select selectAssignee = new Select(assigneeDropdown);

		// Example 1: Select by visible text
		selectAssignee.selectByVisibleText("Sandip Patel - sandip@buildformula.com - 9586275209");

		// Example 2: Select by value (value attribute from <option>)
		selectAssignee.selectByValue("154");

		// Example 3: Select by index (0 is "Select Assignee", 1 is Mihir1, etc.)
		selectAssignee.selectByIndex(5); // This will select "Sunil Gorasiya..."
		
		driver.findElement(By.id("submitEditBrokerSidebarBtn")).click();
		Thread.sleep(2000);	
	}
}
