package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import constant.Constant;
import utilities.FileUploadUtility;
import utilities.PageUtility;

public class LoginPage  {
	public WebDriver driver;
	PageUtility pageutility=new PageUtility();
	FileUploadUtility fileuploadutility=new FileUploadUtility();
	
	@FindBy(xpath="//input[@name='username']")WebElement username;//declare webelements
	@FindBy(xpath="//input[@name='password']")WebElement password;
	@FindBy(xpath="//button[text()='Sign In']")WebElement signin;
	@FindBy(xpath="//p[text()='Dashboard']")WebElement dashboard;
	@FindBy(xpath="//div[contains(@class,'alert-danger')]")WebElement alertmessage;
	
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);//initElmets=static,initElements->initialize webelements
		// TODO Auto-generated constructor stub
	}
	public void enterTheUsername(String user) { 
		username.sendKeys(user);
		
		
	}
	public void enterThePassword(String pass) {
		password.sendKeys(pass);
		
	}
	public void clickSignin() {
		signin.click();
		
	}
	public void dropCountry() {
		pageutility.selectByVisibleTextMethod(alertmessage, null);
		pageutility.selectByValueMethod(alertmessage, null);
		pageutility.selectByIndexMethod(alertmessage, null);
		pageutility.dragAndDropMethod(driver, dashboard, alertmessage);
		pageutility.rightClickMethod(driver, alertmessage);
		pageutility.doubleClickMethod(driver, alertmessage);
		pageutility.mouseHoverMethod(driver, alertmessage);
		pageutility.clickMethod(driver, alertmessage);
		pageutility.javascriptExecutorsendKeysMethod(driver, dashboard);
	
//		fileuploadutility.fileUploadUsingRobotClass(alertmessage, Constant.APPLE);
		
	}
	public boolean isHomePageDisplayed() {
		return dashboard.isDisplayed();
		
	}
	public boolean isAlertDisplayed() {
		return alertmessage.isDisplayed();
		
	}
}
