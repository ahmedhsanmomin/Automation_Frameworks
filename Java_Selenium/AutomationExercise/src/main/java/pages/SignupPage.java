package pages;

import base.BasePage;
import factory.DriverFactory;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import utils.LoggerUtil;
import utils.WaitUtil;

public class SignupPage extends BasePage {

    Logger log = LoggerUtil.getLogger(SignupPage.class);

    public SignupPage(WebDriver driver){
        super(driver);
    }

    private final By detailPageHeading = By.xpath("//b[text()='Enter Account Information']");
    private final By detailPassword = By.cssSelector("#password");
    private final By dayDropdown = By.id("days");
    private final By monthDropdown = By.id("months");
    private final By yearDropdown = By.id("years");
    private final By firstName = By.id("first_name");
    private final By lastName = By.id("last_name");
    private final By address = By.id("address1");
    private final By country = By.id("country");
    private final By state = By.id("state");
    private final By city = By.id("city");
    private final By zipcode = By.id("zipcode");
    private final By mobileNumber = By.id("mobile_number");
    private final By continueButton = By.xpath("//a[normalize-space()='Continue']");

    public boolean isOnSignupDetailPage(){
        WaitUtil.waitForPageLoad();
        return DriverFactory.getDriver().getTitle().equals("Automation Exercise - Signup");
    }

    public void selectTitle(String value) {
        By selectTitle = By.xpath("//label[normalize-space()='" + value + "']");
        click(selectTitle);
    }

    public void enterDetailPassword(String password) {
        type(detailPassword, password);
    }

    public void selectDateOfBirth(String day, String month, String year) {
        selectByVisibleText(dayDropdown, day);
        selectByVisibleText(monthDropdown, month);
        selectByVisibleText(yearDropdown, year);
    }

    public void  enterFirstName(String text){
        type(firstName,text);
    }

    public void  enterLastName(String text){
        type(lastName,text);
    }

    public void enterAddress(String text){
        type(address,text);
    }

    public void selectCountry(String visibleText){
        selectByVisibleText(country,visibleText);
    }

    public void enterState(String text){
        type(state,text);
    }

    public void enterCity(String text){
        type(city,text);
    }

    public void enterZipcode(String text){
        type(zipcode,text);
    }

    public void enterMobileNumber(String text){
        type(mobileNumber,text);
    }

    public boolean isAccountCreated(){
        WaitUtil.waitForPageLoad();
        return isVisible(By.xpath("//b[normalize-space()='Account Created!']"));
    }

    public void clickContinue() {
        click(continueButton);
    }

}
