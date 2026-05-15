package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Set;

public class DirectFlow {

    private WebDriver driver;
    private String url = "https://rahulshettyacademy.com/AutomationPractice/";
    private By usernameField = By.cssSelector("#username");
    private By passwordField = By.cssSelector("#password");
    private By signInButton = By.cssSelector("#signInBtn");


    /**
     * Instanciate chrome browser maximize it and apply implicit wait.
     */
    public void startBrowser(String url){
        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get(url);
    }

    /**
     * Method to find element By locator.
     * @param locator
     * @return
     */
    public WebElement find(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Method to type in a particular element by locator.
     * @param locator
     * @param text
     */
    public void type(By locator, String text){
        find(locator).sendKeys(text);
    }

    /**
     * Method to click on element by locator.
     * @param locator
     */
    public void click(By locator){
        find(locator).click();
    }

//    @Test
//    public void practiceLoginPage(){
//
//        //launch url and verify title
//        startBrowser(url);
//        Assert.assertEquals(driver.getTitle(),"LoginPage Practise | Rahul Shetty Academy");
//
//        type(usernameField,"rahulshettyacademy");
//        type(passwordField,"Learning@830$3mK2");
//        click(signInButton);
//        driver.quit();
//    }

    @Test
    public void practicePage(){
        startBrowser(url);

        // Implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Explicit wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

//        System.out.println(driver.getTitle());
//        Assert.assertEquals(driver.getTitle(), "Practice Page");
//
//        // Radio button
//        WebElement radio1 = driver.findElement(By.cssSelector("input[value='radio1']"));
//        radio1.click();
//        Assert.assertTrue(radio1.isSelected(),"radio button 1 not selected");
//
//        // Type and select dropdown
//        WebElement selectCountry = driver.findElement(By.cssSelector("#autocomplete"));
//        selectCountry.clear();
//        selectCountry.sendKeys("ind");
//        WebElement indiaOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//ul[@id='ui-id-1']//li[2]")));
//        indiaOption.click();
//        Assert.assertEquals(selectCountry.getText(),"India");
//
//        // Select from dropdown
//        Select dropdown = new Select(driver.findElement(By.cssSelector("#dropdown-class-example")));
//        dropdown.selectByValue("option3");
//        Assert.assertEquals(dropdown.getFirstSelectedOption().getText(),"Option3");

//        // CheckBox
//        WebElement checkbox = driver.findElement(By.id("checkBoxOption1"));
//        checkbox.click();
//        Assert.assertTrue(checkbox.isSelected());

//        // Switching windows
//        String parentWindow = driver.getWindowHandle();
//        driver.findElement(By.id("openwindow")).click();
//        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
//        Set<String> allWindows = driver.getWindowHandles();
//        for (String window : allWindows) {
//            if (!window.equals(parentWindow)) {
//                driver.switchTo().window(window);
//                break;
//            }
//        }
//        driver.manage().window().maximize();
//        wait.until(webDriver ->
//                        ((JavascriptExecutor) webDriver)
//                                .executeScript("return document.readyState")
//                                .equals("complete"));
//        Assert.assertTrue(driver.findElement(By.linkText("Get This Domain")).isDisplayed());
//        System.out.println(driver.getTitle());

        // Switch Tab
        String parentTab = driver.getWindowHandle();
        System.out.println(parentTab);
        driver.findElement(By.cssSelector("#opentab")).click();


        driver.quit();
    }

}
