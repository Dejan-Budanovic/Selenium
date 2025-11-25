import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;

public class Domaci3B {

    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.amazon.com/Selenium-Framework-Design-Data-Driven-Testing/dp/1788473574/ref=sr_1_2?dchild=1&keywords=selenium+test&qid=1631829742&sr=8-2");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        WebElement addToCCartButton = driver.findElement(By.id("add-to-cart-button-ubb"));
        addToCCartButton.click();

        driver.manage().deleteAllCookies();

        driver.navigate().refresh();

        //-----------------------

        WebElement cartItemsCount = driver.findElement(By.id("nav-cart-count"));
        Assert.assertEquals("0", cartItemsCount.getText());

        WebElement emptyCartMessage = driver.findElement(By.className("sc-your-amazon-cart-is-empty"));
        String expectedEmptyCartMessage = "Your Amazon Cart is empty";
        Assert.assertEquals(expectedEmptyCartMessage, emptyCartMessage.getText());
    }
}
