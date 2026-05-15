package pages;

import base.BasePage;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.LoggerUtil;

public class HomePage extends BasePage {
    Logger log = LoggerUtil.getLogger(HomePage.class);

    //Constructor
    public HomePage(WebDriver driver) {
        super(driver);
    }

    //Locators
    By homeButton = By.partialLinkText("Home");
    By productsButton = By.linkText(" Products");
    By cartButton = By.linkText(" Cart");
    By signupLoginButton = By.partialLinkText("Signup / Login");
    By testCasesButton = By.linkText(" Test Cases");
    By apiTestingButton = By.linkText(" API Testing");
    By videoTutorialsButton = By.linkText(" Video Tutorials");
    By contactUsButton = By.linkText(" Contact us");
    By deleteAccountButton = By.partialLinkText(" Delete Account");
    By accountDeleteText = By.xpath("//b[normalize-space()='Account Deleted!']");

    //Methods/Actions

    /**
     * Verify that Home Page is visible.
     */
    public boolean isHomePageDisplayed() {
        log.info("Verifying that Home Page is visible.");
        return find(homeButton).isDisplayed();
    }

    /**
     * Click on Signin and Login Button.
     */
    public void clickSigninLoginButton() {
        log.info("Clicking SignUp / Login button.");
        click(signupLoginButton);
    }

    /**
     * Click on Products Button.
     */
    public void clickProductsButton() {
        log.info("Clicking Products button.");
        click(productsButton);
    }

    /**
     * Click on Cart Button.
     */
    public void clickCartButton() {
        log.info("Clicking Cart button.");
        click(cartButton);
    }

    /**
     * Click on Contact Us Button.
     */
    public void clickContactUsButton() {
        log.info("Clicking ContactUs button");
        click(contactUsButton);
    }

    public boolean isProfileNameVisible() {
        return find(By.partialLinkText(" Logged in as ")).isDisplayed();
    }

    public void clickDeleteAccount() {
        click(deleteAccountButton);
    }

    public boolean isAccountDeleted() {
        return find(accountDeleteText).isDisplayed();
    }
}
