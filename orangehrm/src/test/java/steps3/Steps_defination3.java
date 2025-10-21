package steps3;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import ReportingUtil.Reporters;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Steps_defination3 {
	
	WebDriver driver;
	
	Reporters R1;
	
	@Given("User launch chrome browser")
	public void user_launch_chrome_browser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    
	}
	
	@When("User opens URL {string}")
	public void user_opens_url(String URL) throws Throwable, IOException {
		driver.get(URL);
		
		R1 = new Reporters();
		R1.CreateHTMLReport("skills");
		R1.logger(driver, "URL launch", "succesfully launched");
		
	   
	}
	
	@When("User enters username as {string} and password as {string}")
	public void user_enters_username_as_and_password_as(String Admin, String admin123) throws Throwable, IOException {
		driver.findElement(By.name("username")).sendKeys("Admin");
	    driver.findElement(By.name("password")).sendKeys("admin123");
	    driver.findElement(By.xpath("//button[text()=' Login ']")).click();
	    driver.findElement(By.xpath("//span[text()='Admin']")).click();
	    
	    R1.logger(driver, "Login credentials", "After entering credentials");
	   
	}
	
	@Then("Navigate to Skills Page")
	public void navigate_to_skills_page() throws Throwable, IOException {
		 driver.findElement(By.xpath("//span[text()='Qualifications ']")).click();
		 driver.findElement(By.xpath("//a[text()='Skills']")).click();
		 driver.findElement(By.xpath("//button[text()=' Add ']")).click();
		 
		 R1.logger(driver, "skills page", "Before entering details");
	   
	}
	
	@When("Add Skills Records with Name as {string} Descrip as {string}")
	public void add_skills_records_with_name_as_descrip_as(String Soap, String soap1) throws Throwable, IOException {
		driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]")).sendKeys("salar");
	    driver.findElement(By.xpath("//textarea[@placeholder='Type description here']")).sendKeys("salar1");
	    driver.findElement(By.xpath("//button[text()=' Save ']")).click();
	    
	    R1.logger(driver, "Skills details", "After entering details");
	   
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
