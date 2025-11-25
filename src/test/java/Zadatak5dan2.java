import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Zadatak5dan2 {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://practicetestautomation.com/");

        Thread.sleep(3000);
        WebElement practiceLink = driver.findElement(By.cssSelector("a[href='https://practicetestautomation.com/practice/']"));
        practiceLink.click();
        Thread.sleep(3000);
        WebElement testLoginPage = driver.findElement(By.cssSelector("a[href=\"https://practicetestautomation.com/practice-test-login/\"]"));
        testLoginPage.click();
        Thread.sleep(3000);
        WebElement usernameInput = driver.findElement(By.id("username"));
        usernameInput.sendKeys("student");
        WebElement passwordInput = driver.findElement(By.id("password"));
        passwordInput.sendKeys("Password123");
        WebElement submitButton = driver.findElement(By.id("submit"));
        submitButton.click();


        String expectedURL = "https://practicetestautomation.com/logged-in-successfully/";
        Assert.assertEquals(driver.getCurrentUrl(), expectedURL);

        String expectedTitle = "Logged In Successfully | Practice Test Automation";
        Assert.assertEquals(driver.getTitle(), expectedTitle);

        WebElement a = driver.findElement(By.linkText("Log out"));

        Assert.assertTrue(a.isDisplayed());


        //6dZS.6)eL8@$j9q



    }
}
