using NUnit.Framework;
using NUnit.Framework.Internal;
using OpenQA.Selenium;
using OpenQA.Selenium.Chrome;
using OpenQA.Selenium.Remote;
using OpenQA.Selenium.Support.UI;

namespace CsharpSeleniumAutomationBasics
{
    public class Tests
    {
        private IWebDriver driver;
        private By usernameField = By.CssSelector("#username");
        private By passwordField = By.CssSelector("#password");
        private By signInButton = By.CssSelector("#signInBtn");
        private By userTypeRadioButton = By.CssSelector(".radiotextsty");
        private By userRadio = By.CssSelector("input[value='user']");
        private By confirmationCancel = By.CssSelector("#cancelBtn");
        private By confirmationOkay = By.CssSelector("#okayBtn");

        public Tests(IWebDriver driver)
        {
            this.driver = driver;
        }

        public void StartBrowser(String url)
        {
            driver = new ChromeDriver();
            driver.Manage().Timeouts().ImplicitWait = TimeSpan.FromSeconds(5);
            driver.Manage().Window.Maximize();
            driver.Navigate().GoToUrl(url);
        }

        /// <summary>
        /// Method to find element By locator.
        /// </summary>
        /// <param name="locator"></param>
        /// <returns></returns>
        public IWebElement Find(By locator)
        {
            WebDriverWait wait = new WebDriverWait(driver, TimeSpan.FromSeconds(10));

            return wait.Until(driver =>
            {
                try
                {
                    var element = driver.FindElement(locator);
                    return element.Displayed ? element : null;
                }
                catch (StaleElementReferenceException)
                {
                    return null;
                }
            });
        }

        /// <summary>
        /// Method to type in a particular element by locator.
        /// </summary>
        /// <param name="locator"></param>
        /// <param name="text"></param>
        public void Type(By locator, String text)
        {
            Find(locator).SendKeys(text);
        }

        /// <summary>
        /// Method to find List of elements
        /// </summary>
        /// <param name="locator"></param>
        /// <returns></returns>
        public IList<IWebElement> FindAll(By locator)
        {
            WebDriverWait wait = new WebDriverWait(driver, TimeSpan.FromSeconds(10));

            wait.PollingInterval = TimeSpan.FromMilliseconds(500);
            wait.IgnoreExceptionTypes(
                typeof(NoSuchElementException),
                typeof(StaleElementReferenceException)
            );

            return wait.Until(d =>
            {
                var elements = d.FindElements(locator);
                return elements.Count > 0 && elements.All(e => e.Displayed)
                    ? elements
                    : null;
            });
        }

        /**
         * Method to click on element by locator.
         * @param locator
         */
        public void Click(By locator)
        {
            WebDriverWait wait = new WebDriverWait(driver, TimeSpan.FromSeconds(10));
            IWebElement element = wait.Until(d =>
            {
                var el = d.FindElement(locator);
                return (el.Displayed && el.Enabled) ? el : null;
            });

            element.Click();
        }

        [TearDown]
        public void TearDown()
        {
            if (driver != null)
            {
                try
                {
                    // Try to quit the browser gracefully
                    driver.Quit();
                }
                catch
                {
                    // Ignore exceptions from Quit; ensure disposal happens below
                }
                finally
                {
                    // Ensure the driver is disposed
                    driver.Dispose();
                    driver = null;
                }
            }
        }

        [Test]
        public void practiceLoginPage()
        {
            //Instanciate chrome browser maximize it and apply implicit wait
            StartBrowser("https://rahulshettyacademy.com/loginpagePractise/");                       
            
            Console.WriteLine(driver.Title.ToString());
            Assert.That(driver.Title, Is.EqualTo("LoginPage Practise | Rahul Shetty Academy"));

            Type(usernameField, "rahulshettyacademy");
            Type(passwordField, "Learning@830$3mK2");            
            FindAll(userTypeRadioButton)[1].Click();
            Click(confirmationOkay);
            Assert.That(Find(userRadio).Selected, Is.True);            

            driver.Quit();
        }
    }
}
