package testscript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class Login extends Base {
	@Test
	public void login() {
		String username="admin";
		String password="admin";
		
		WebElement uname=driver.findElement(By.xpath("//input[@name='username']"));
		uname.sendKeys(username);
		WebElement pwd=driver.findElement(By.xpath("//input[@name='password']"));
		pwd.sendKeys(password);
		WebElement butt=driver.findElement(By.xpath("//button[text()='Sign In']"));
		butt.click();
		
	
	}
	@Test
	public void usernameCorrect() {
		String username="admin";
		String password="admin#123";
		
		WebElement uname=driver.findElement(By.xpath("//input[@name='username']"));
		uname.sendKeys(username);
		WebElement pwd=driver.findElement(By.xpath("//input[@name='password']"));
		pwd.sendKeys(password);
		WebElement butt=driver.findElement(By.xpath("//button[text()='Sign In']"));
		butt.click();
		
	}
	@Test
	public void passwordCorrect() {
		String username="ad#123";
		String password="admin";
		
		WebElement uname=driver.findElement(By.xpath("//input[@name='username']"));
		uname.sendKeys(username);
		WebElement pwd=driver.findElement(By.xpath("//input[@name='password']"));
		pwd.sendKeys(password);
		WebElement butt=driver.findElement(By.xpath("//button[text()='Sign In']"));
		butt.click();
		
	}
	@Test
	public void incorrectLogin() {
		String username="ad#123";
		String password="ad@123";
		
		WebElement uname=driver.findElement(By.xpath("//input[@name='username']"));
		uname.sendKeys(username);
		WebElement pwd=driver.findElement(By.xpath("//input[@name='password']"));
		pwd.sendKeys(password);
		WebElement butt=driver.findElement(By.xpath("//button[text()='Sign In']"));
		butt.click();
		
	}
		
	}
	
	
	
	
	


