package base;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait ;

    public BasePage(WebDriver driver){
        this.driver= driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Method to find element By locator.
     * @param locator
     * @return
     */
    public WebElement find(By locator) {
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

    public void clickWhenClickable(By locator){
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    public void clearAndType(By locator, String text){
        WebElement element = find(locator);
        element.clear();
        element.sendKeys(text);
    }

    public String getText(By locator){
        return find(locator).getText();
    }

    public boolean isVisible(By locator){
        try{
            return find(locator).isDisplayed();
        } catch (Exception e){
            return false;
        }
    }

    public WebElement waitForPresence(By locator){
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public boolean waitForInvisibility(By locator){
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public String getAttribute(By locator, String attribute){
        return find(locator).getAttribute(attribute);
    }

    public void scrollToElement(By locator){
        WebElement element = find(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public void jsClick(By locator){
        WebElement element = find(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    public void selectByVisibleText(By locator, String text){
        Select select = new Select(find(locator));
        select.selectByVisibleText(text);
    }

    public void clickWithRetry(By locator, int attempts){
        for(int i = 0; i < attempts; i++){
            try{
                click(locator);
                return;
            } catch (Exception e){
                System.out.println("Retrying click...");
            }
        }
        throw new RuntimeException("Failed to click after retries");
    }

    public void waitForPageLoad(){
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(
                webDriver -> ((JavascriptExecutor) webDriver)
                        .executeScript("return document.readyState").equals("complete")
        );
    }



}
