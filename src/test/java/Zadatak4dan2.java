import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Zadatak4dan2 {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://duckduckgo.com/");
        Thread.sleep(2000);
        WebElement searchBox = driver.findElement(By.id("searchbox_input"));
        searchBox.sendKeys("Wikipedia");
        Thread.sleep(2000);
        WebElement searchButton = driver.findElement(By.cssSelector("button[type='submit']"));
        searchButton.click();
        Thread.sleep(2000);
        WebElement wikipediaLink = driver.findElement(By.cssSelector("a[data-testid='result-title-a']"));
        wikipediaLink.click();
        Thread.sleep(2000);
        WebElement wikipediaSearch = driver.findElement(By.id("searchInput"));
        wikipediaSearch.sendKeys("Nikola Tesla");
        Thread.sleep(2000);
        WebElement wikipediaSearchButton = driver.findElement(By.cssSelector("button[type='submit']"));
        wikipediaSearchButton.click();





    }
}
