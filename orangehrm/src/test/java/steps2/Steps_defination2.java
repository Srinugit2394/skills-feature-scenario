package steps2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Steps_defination2 {
	
	WebDriver driver= hooks1.driver;
	
	
	
	@When("User opens URL {string}")
	public void user_opens_url(String TESTURL) {
	    driver.get(TESTURL);
	    
	}
	
	@When("User enters username as {string} and password as {string}")
	public void user_enters_username_as_and_password_as(String Admin, String admin123) {
		driver.findElement(By.name("username")).sendKeys("Admin");
	    driver.findElement(By.name("password")).sendKeys("admin123");
	    driver.findElement(By.xpath("//button[text()=' Login ']")).click();
	    
	    
	}
	
	@Then("Navigate to Nation Page")
	public void navigate_to_nation_page() {
		driver.findElement(By.xpath("//span[text()='Admin']")).click();
		 driver.findElement(By.xpath("//a[text()='Nationalities']")).click();
		 driver.findElement(By.xpath("//button[text()=' Add ']")).click();
	    
	}
	
	@When("Add Nation Records with Name as {string}")
	public void add_nation_records_with_name_as(String sai222) {
		driver.findElement(By.xpath(" (//input[@class='oxd-input oxd-input--active'])[2]")).sendKeys("sai222");
	    driver.findElement(By.xpath("//button[text()=' Save ']")).click();
	    
	}
	
	@When("Click on logout button")
	public void click_on_logout_button() {
		//Welcome
		//Logout
	    
	}
	
	

}
