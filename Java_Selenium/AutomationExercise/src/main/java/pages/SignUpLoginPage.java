package pages;

import base.BasePage;
import factory.DriverFactory;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import utils.LoggerUtil;
import utils.WaitUtil;

public class SignUpLoginPage extends BasePage {

    Logger log = LoggerUtil.getLogger(SignUpLoginPage.class);

    // Constructor
    public SignUpLoginPage(WebDriver driver){
        super(driver);
    }

    // Locators
    private By loginButton = By.linkText("Login");
    private By loginEmail = By.xpath("//input[@data-qa='login-email']");
    private By loginpassword = By.xpath("//input[@placeholder='Password']");
    private By signUpButton = By.xpath("//button[normalize-space()='Signup']");
    private By newName = By.xpath("//input[@name='name']");
    private By newEmail = By.xpath("//input[@data-qa='signup-email']");
    private By loginHeading = By.xpath("//h2[normalize-space()='Login to your account']");

    // Actions

    public boolean isLoginSignUpButtonDisplayed() {
        log.info("Verifying Login and SignUp button is displayed");
        return isVisible(loginButton) || isVisible(signUpButton);
    }

    public boolean isOnSignupLoginPage(){
        WaitUtil.waitForPageLoad();
        return DriverFactory.getDriver().getTitle()
                .equals("Automation Exercise - Signup / Login");
    }

    public void enterNewUserName(String userName) {
        type(newName, userName);
    }

    public void enterNewEmail(String email) {
        type(newEmail, email);
    }

    public void clickSignUpButton() {
        click(signUpButton);
    }

    public boolean isLoginTextVisible() {
        return find(loginHeading).isDisplayed();
    }

    public void loginWithCredentials(String email, String password) {
        type(loginEmail, email);
        type(loginpassword, password);
        click(loginButton);
    }
}