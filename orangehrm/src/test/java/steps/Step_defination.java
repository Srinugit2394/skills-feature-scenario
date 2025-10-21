package steps;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import ReportingUtil.Reporters;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Step_defination {
	
	WebDriver driver;
	
	Reporters R1;
	
	
	@Given("User launch chrome browser")
	public void user_launch_chrome_browser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	   
	}
	
	@When("User opens URL {string}")
	public void user_opens_url(String string) throws Throwable, IOException {
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		R1= new Reporters();
		R1.CreateHTMLReport("Jobs Records");
		R1.logger(driver, "URL launch", "sucessfully launched");
	    
	}
	
	@When("User enters username as {string} and password as {string}")
	public void user_enters_username_as_and_password_as(String Admin, String admin123) throws Throwable, IOException {
		driver.findElement(By.name("username")).sendKeys("Admin");
	    driver.findElement(By.name("password")).sendKeys("admin123");
	    driver.findElement(By.xpath("//button[text()=' Login ']")).click();
	    driver.findElement(By.xpath("//span[text()='Admin']")).click();
	    
	    R1.logger(driver, "Login credentials", "entering login credentials");
	   
	}
	
	@Then("Navigate to Jobs Page")
	public void navigate_to_jobs_page() throws Throwable, IOException {
		 driver.findElement(By.xpath("//span[text()='Job ']")).click();
		 driver.findElement(By.xpath("//a[normalize-space()='Job Titles']")).click();
		 driver.findElement(By.xpath("//button[text()=' Add ']")).click();
		 
		 R1.logger(driver, "Job page", "Before entering details");
	   
	}
	
	@When("Add Jobs Records with Jtitle as {string} Jdescr as {string}  and Jnote as {string}")
	public void add_jobs_records_with_jtitle_as_jdescr_as_and_jnote_as(String jtitle1, String jdescr1, String jnote1) throws InterruptedException, IOException {
		driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]")).sendKeys("jtitle1");
	    driver.findElement(By.xpath("//textarea[@placeholder='Type description here']")).sendKeys("jdescr1");
	    driver.findElement(By.xpath("//textarea[@placeholder='Add note']")).sendKeys("jnote1");
	    driver.findElement(By.xpath("//button[text()=' Save ']")).click();  
	    
	    R1.logger(driver, "Job details", "After entering job details");
	}
	
	@When("Click on logout button")
	public void click_on_logout_button() {
		//Welcome
		//Logout
	   
	}
	
	@Then("Close Browser")
	public void close_browser() {
		//driver.quit();
	    R1.closeReport();
	}
	

}
