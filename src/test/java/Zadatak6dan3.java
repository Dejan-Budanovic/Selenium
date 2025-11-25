import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Zadatak6dan3 {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.navigate().to("https://wordpress.com/");

        String userEmail = "dejanbudanovic@yahoo.com";
        String userPassword = "6dZS.6)eL8@$j9q";
        String username = "dejanbudanovic";

        Thread.sleep(3000);
        WebElement logInBtn = driver.findElement(By.linkText("Log in"));
        logInBtn.click();
        Thread.sleep(3000);
        WebElement userNameTextArea = driver.findElement(By.id("usernameOrEmail"));
        userNameTextArea.sendKeys(userEmail);
        WebElement continueBtn = driver.findElement(By.cssSelector("button[type='submit']"));
        continueBtn.click();
        Thread.sleep(1000);
        WebElement passwordTextArea = driver.findElement(By.id("password"));
        passwordTextArea.sendKeys(userPassword);
        continueBtn.click();
        Thread.sleep(7000);


        WebElement userImg = driver.findElement( By.cssSelector("img[alt='dejanbudanovic']"));
        WebElement welcomeMsg = driver.findElement(By.className("masterbar__item-howdy-howdy"));
        WebElement accDetails = driver.findElement(By.className("masterbar__item-howdy-account-details"));
        WebElement accDetailsSpan = accDetails.findElement(By.className("display-name"));
        Assert.assertTrue(userEmail.contains(userImg.getAttribute("alt")));
        Assert.assertTrue(welcomeMsg.getText().contains(username));
        Assert.assertEquals(accDetailsSpan.getText(), username);







    }
}
