package rahulshettyacademy.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
//import org.openqa.selenium.support.ui.ExpectedConditions;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class CheckoutPage extends AbstractComponent {
	
	WebDriver driver;
	
	@FindBy(css=".action__submit")
	private WebElement submit;
	
	@FindBy(css="[placeholder='Select Country']")
	private WebElement country;
	
	@FindBy(xpath="(//button[contains(@class, 'ta-item')])[2]")
	private WebElement selectCountry;
	
	private By results= By.cssSelector(".ta-results");
	
	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	public void selectCountry(String countryName) {
		Actions a = new Actions(driver);
		a.sendKeys(country, countryName).build().perform();
		waitForElementToAppear(results);
		selectCountry.click();
		
	}
	public ConfirmationPage submitOrder() throws InterruptedException {
		//JavascriptExecutor js= (JavascriptExecutor)driver;
		//js.executeScript("window.scrollBy(1050, 1000)");
		driver.manage().window().setSize(new Dimension(1440,900));
		submit.click();
		return new ConfirmationPage(driver);
	}
	
}
