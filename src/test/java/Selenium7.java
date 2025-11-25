import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium7 {
    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.navigate().to("https://wordpress.com/");

        Cookie cookie = new Cookie("wordpress_logged_in" ,"dejanbudanovic5ecc751d01%7C1858364570%7CxUvUSFR4YoozRvOR93W2ZWMhXehqXT14pr20Z85duX3%7C5c88b1fb6ebacb8f1370a311b4a07be6563391094e4efa2b09e07c5da420f787");
        driver.manage().addCookie(cookie);
        driver.navigate().refresh();

        driver.manage().deleteCookieNamed("wordpress_logged_in");
        driver.manage().deleteCookie(cookie);
        driver.manage().deleteAllCookies();


    }
}
