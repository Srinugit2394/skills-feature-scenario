package steps2;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class hooks1 {
	
	static WebDriver driver;
	
	@Before
	
	public void user_launch_chrome_browser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	   System.out.println("hook passed");
	}
	
	@After
	public void close_browser() {		
		System.out.println("hook1 passed");
		driver.quit();
	}
	
	
}
