package pom_Pack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class IrctcRegPage {
	WebDriver driver;
	public IrctcRegPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);	
	}
	@FindBy (id="userName")
	private WebElement username;
	
	@FindBy (id="fullName")
	private WebElement fullname;
	
	@FindBy (id="usrPwd")
	private WebElement password;
	
	@FindBy (id="cnfUsrPwd")
	private WebElement confirmpassword;
	
	@FindBy (id="email")
	private WebElement email;	
	

	@FindBy (id="mobile")
	private WebElement moblieNo;	
	
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement register;


	public WebElement getUsername() {
		return username;
	}


	public WebElement getFullname() {
		return fullname;
	}


	public WebElement getPassword() {
		return password;
	}


	public WebElement getConfirmpassword() {
		return confirmpassword;
	}


	public WebElement getEmail() {
		return email;
	}


	public WebElement getMoblieNo() {
		return moblieNo;
	}
	
	public WebElement getRegister() {
		return register;
	}
		
		public void  IrctcloginMethod (String un, String fn, String pwd, String cnfpwd, String email, String mNo ) {
			getUsername().sendKeys(un);
			getFullname().sendKeys(fn);
			getPassword().sendKeys(pwd);
			getConfirmpassword().sendKeys(cnfpwd);
			getEmail().sendKeys(email);
			getMoblieNo().sendKeys(mNo);
			getRegister().click();
		}

		
	}