package tests;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SignUpLoginPage;
import pages.SignupPage;
import utils.LoggerUtil;

import static factory.DriverFactory.getDriver;

public class TC_01_register_user extends BaseTest {

    private final Logger log = LoggerUtil.getLogger(TC_01_register_user.class);
    private final By createAccountButton = By.xpath("//button[normalize-space()='Create Account']");

    final String username = "Ahmed";

    @Test
    public void TC_01_Register_New_User() {

        String email = "test" + System.currentTimeMillis() + "@gmail.com";

        WebDriver driver = getDriver();

        HomePage homePage = new HomePage(driver);
        SignUpLoginPage signUpLoginPage = new SignUpLoginPage(driver);
        SignupPage signupPage = new SignupPage(driver);

        log.info("Test Started: Register New User");

        Assert.assertTrue(homePage.isHomePageDisplayed(),
                "Home page not displayed");

        homePage.clickSigninLoginButton();

        Assert.assertTrue(signUpLoginPage.isOnSignupLoginPage(),
                "Title doesnot match the expected signup login title page.");

        signUpLoginPage.enterNewUserName(username);
        signUpLoginPage.enterNewEmail(email);
        signUpLoginPage.clickSignUpButton();

        Assert.assertTrue(signupPage.isOnSignupDetailPage(),
                "Title doesnot match the expected signup details title page.");

        signupPage.selectTitle("Mr.");
        signupPage.enterDetailPassword("password");
        signupPage.selectDateOfBirth("2","May","2020");
        signupPage.enterFirstName("Ahmed");
        signupPage.enterLastName("Test");
        signupPage.enterAddress("This is my address");
        signupPage.selectCountry("India");
        signupPage.enterState("Gujarat");
        signupPage.enterCity("Ahmedabad");
        signupPage.enterZipcode("123456");
        signupPage.enterMobileNumber("1234567890");
        signupPage.click(createAccountButton);

        Assert.assertTrue(signupPage.isAccountCreated(),
                "Account created message not found");

        signupPage.clickContinue();
        Assert.assertTrue(homePage.isProfileNameVisible(),
                "Logged in as text not visible.");

        homePage.clickDeleteAccount();
        Assert.assertTrue(homePage.isAccountDeleted(),
                "Account Deleted message not visible.");

        log.info("User registration steps executed successfully");
    }
}