package orangepack;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Orange1 {
	
	WebDriver driver;
	@Test
	
	public void Basic() {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.findElement(By.name("username")).sendKeys("Admin");
	    driver.findElement(By.name("password")).sendKeys("admin123");
	    driver.findElement(By.xpath("//button[text()=' Login ']")).click();
	    driver.findElement(By.xpath("//span[text()='Admin']")).click();
	    
	    driver.findElement(By.xpath("//span[text()='Job ']")).click();
	    driver.findElement(By.xpath("//a[normalize-space()='Job Titles']")).click();
	    driver.findElement(By.xpath("//button[text()=' Add ']")).click();
	    driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]")).sendKeys("srinu1");
	    driver.findElement(By.xpath("//textarea[@placeholder='Type description here']")).sendKeys("john2");
	    driver.findElement(By.xpath("//textarea[@placeholder='Add note']")).sendKeys("nota");
	    driver.findElement(By.xpath("//button[text()=' Save ']")).click();
	    
	    driver.findElement(By.xpath("//span[text()='Qualifications ']")).click();
	    driver.findElement(By.xpath("//a[text()='Skills']")).click();
	    driver.findElement(By.xpath("//button[text()=' Add ']")).click();
	    driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]")).sendKeys("mca");
	    driver.findElement(By.xpath("//textarea[@placeholder='Type description here']")).sendKeys("mba");
	    driver.findElement(By.xpath("//button[text()=' Save ']")).click();
	    
	    driver.findElement(By.xpath("//a[text()='Nationalities']")).click();
	    driver.findElement(By.xpath("//button[text()=' Add ']")).click();
	    driver.findElement(By.xpath(" (//input[@class='oxd-input oxd-input--active'])[2]")).sendKeys("sairam1");
	    driver.findElement(By.xpath("//button[text()=' Save ']")).click();
	   
	  
	   
	    		
	  
	    
	    		
	    		
	    
	  
	 
	  
	 
	    
	    		
	    		
	    		
	
	
		
		
		
		

}
}
