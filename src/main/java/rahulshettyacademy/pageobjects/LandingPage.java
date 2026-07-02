package rahulshettyacademy.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent {
	WebDriver driver;
	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	//Login
			//WebElement userName= driver.findElement(By.id("userEmail"));
			//PageFactory
			@FindBy(id="userEmail")
			WebElement userEmail;
			
			//Password
			@FindBy(id="userPassword")
			WebElement password; 
			//Login
			@FindBy(id="login")
			WebElement login; 
			//ErrorMessage
			@FindBy(css="[class*='flyInOut']")
			WebElement errorMessage;
			
			public ProductCatalogue loginApplication(String email,String pwd ) {
				userEmail.sendKeys(email);
				password.sendKeys(pwd);
				login.click();
				ProductCatalogue productCatalogue = new ProductCatalogue(driver);
				return productCatalogue;
				
			}
			
			public String getErrorMessage() {
				waitForWebElementToAppear(errorMessage);
				return errorMessage.getText();
			}
			public void goTo() {
				driver.get("https://rahulshettyacademy.com/client/#/auth/login");
			}
}
