package tests;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SignUpLoginPage;
import pages.SignupPage;
import utils.LoggerUtil;

import static factory.DriverFactory.getDriver;

public class TC_02_login_user_with_correct_username_password extends BaseTest{

    private final Logger log = LoggerUtil.getLogger(TC_02_login_user_with_correct_username_password.class);

    @Test
    public void TC_02_login_user_with_correct_username_password() {
        WebDriver driver = getDriver();
        HomePage homePage = new HomePage(driver);
        SignUpLoginPage signUpLoginPage = new SignUpLoginPage(driver);
        SignupPage signupPage = new SignupPage(driver);

        log.info("Test Started: Login user with correct username and password.");
        Assert.assertTrue(homePage.isHomePageDisplayed(),
                "Home page not displayed");

        log.info("Click on 'Signup / Login' button.");
        homePage.clickSigninLoginButton();

        log.info("Verify 'Login to your account' is visible.");
        Assert.assertTrue(signUpLoginPage.isLoginTextVisible(),
                "'Login to your account' text is not visible.");

        log.info("Enter correct email address and password and click 'Login' button.");
        signUpLoginPage.loginWithCredentials("amomin533@yopmail.com", "password");

        log.info("Verify that 'Logged in as username' is visible");
        Assert.assertTrue(homePage.isProfileNameVisible(),
                "Logged in as text not visible.");

        log.info("Click 'Delete Account' button.");
        homePage.clickDeleteAccount();

        log.info("Verify that 'ACCOUNT DELETED!' is visible.");
        Assert.assertTrue(homePage.isAccountDeleted(),
                "'Account Deleted' message not visible.");
    }
}
