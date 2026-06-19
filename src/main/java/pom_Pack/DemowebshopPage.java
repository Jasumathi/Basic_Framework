package pom_Pack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DemowebshopPage {
	WebDriver driver;
	public DemowebshopPage(WebDriver driver){
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "gender-male")
	private WebElement male_gender;

	@FindBy(id = "gender-female")
	private WebElement female_gender;

	@FindBy(id = "FirstName")
	private WebElement firstname;
	
	@FindBy(id = "LastName")
	private WebElement lastname;
	
	@FindBy(id = "Email")
	private WebElement email;

	@FindBy(id = "Password")
	private WebElement pwd;
	
	@FindBy(id = "ConfirmPassword")
	private WebElement cnfpwd;
	
	@FindBy(id = "register-button")
	private WebElement registerbtn;
	
	
	public WebElement getmale_gender() {
		return male_gender;
	}
	
	public WebElement getfemale_gender() {
		return female_gender;
	}

	public WebElement getFirstname() {
		return firstname;
	}

	public WebElement getLastname() {
		return lastname;
	}

	public WebElement getEmail() {
		return email;
	}

	public WebElement getPwd() {
		return pwd;
	}

	public WebElement getCnfpwd() {
		return cnfpwd;
	}

	public WebElement getRegisterbtn() {
		return registerbtn;
	}


	public void PDMale(String fn,String ln,String email, String pwd, String cnfpwd) {
		getmale_gender().click();
		getFirstname().sendKeys(fn);
		getLastname().sendKeys(ln);
		getEmail().sendKeys(email);
		getPwd().sendKeys(pwd);
		getCnfpwd().sendKeys(cnfpwd);
		getRegisterbtn().click();
		
	}
	
	public void PDFemale(String fn,String ln,String email, String pwd, String cnfpwd) {
		getfemale_gender().click();
		getFirstname().sendKeys(fn);
		getLastname().sendKeys(ln);
		getEmail().sendKeys(email);
		getPwd().sendKeys(pwd);
		getCnfpwd().sendKeys(cnfpwd);
		getRegisterbtn().click();
		
	}

	
}
