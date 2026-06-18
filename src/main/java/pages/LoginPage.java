package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	private WebDriver driver;
	
	private By userName = By.id("identifierId");
	private By next = By.xpath("//*[text()='Next']");
	private By passWord = By.xpath("//input[@id='user[password]']");
	private By login = By.xpath("//input[@type='submit']");

	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void enterUsername(String username) {
		driver.findElement(userName).sendKeys(username);
	}
	public void clicknext() {
		driver.findElement(next).click();

	}

	public void enterpassword(String password) {
		driver.findElement(passWord).sendKeys(password);
	}

	public void clickLogin() {
		driver.findElement(login).click();

	}
}
