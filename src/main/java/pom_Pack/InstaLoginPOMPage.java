package pom_Pack;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class InstaLoginPOMPage {
	WebDriver driver;
	
	public  InstaLoginPOMPage(WebDriver driver) {
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name = "email")
	private WebElement username;
	
	@FindBy(name = "pass")
	private WebElement password;
	
	@FindBy(xpath = "//span[.='Log in']")
	private WebElement login;

	public WebElement getUsername() {
		return username;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getLogin() {
		return login;
	}

	public void InstaLoginMethod(String un, String pw) {
		getUsername().sendKeys(un);
		getPassword().sendKeys(pw);
		getLogin().click();
	}
		
	}
