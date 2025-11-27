import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;
import org.openqa.selenium.Cookie;

import java.time.Duration;

public class Domaci4 {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    @BeforeMethod
    public void pageSetUp() {

        driver.navigate().to("https://demoqa.com/login");

        Cookie cookie1 = new Cookie("APISID", "s2cNqNaGldOCZKVg/ALOsfJ6ZXy6jVVbwy");
        Cookie cookie2 = new Cookie("HSID", "APFpf7t6WAZVWyogN");
        Cookie cookie3 = new Cookie("NID", "525=OtZEaL4W9c61dkHgbNc5fZHLnXlAHfc8twMRTEEgmCABpt-DnJ-6EIjbaS6wJVBaku9BchDvqfeobgQv-DKgiw2KWlJO2dwx41vfHMaAQfAaW1fo_14NtzEra9lJvwtq-hXk735oWf4J0gqahrOUDBu-rn0W9Q2cTOLq5W7hszhyOGJFRzPboy3gg1V3YXsKlJGZKK0S");
        Cookie cookie4 = new Cookie("SAPISID", "a9j6KyEGFEYM4FFx/AVMgEyatQaVkyVN5S");
        Cookie cookie5 = new Cookie("SID", "g.a0002AieCbLVsfKS0ZAHUve3jN8rXgDlSmCNHnwXo3prTll-PBLKiTNTW1A8riWFRrBUMB6CSwACgYKAXgSARESFQHGX2MiHj-BcEtJQ6PZq_IHLiKiIRoVAUF8yKqFd-tlyo2DY7u9lkTTb_w70076");
        Cookie cookie6 = new Cookie("SSID", "AwQ-8lkeIBa8VFF86");
        Cookie cookie7 = new Cookie("__Secure-1PAPISID", "a9j6KyEGFEYM4FFx/AVMgEyatQaVkyVN5S");
        Cookie cookie8 = new Cookie("__Secure-1PSID", "g.a0002AieCbLVsfKS0ZAHUve3jN8rXgDlSmCNHnwXo3prTll-PBLKB22JEyeFiw-tbBYdNGgxDwACgYKAUUSARESFQHGX2Mi7ZJJVx83ikW1Q0iMwk8aKRoVAUF8yKrXFQZs6zN_77ybJaFDFQjq0076");
        Cookie cookie9 = new Cookie("__Secure-3PAPISID", "a9j6KyEGFEYM4FFx/AVMgEyatQaVkyVN5S");
        Cookie cookie10 = new Cookie("__Secure-3PSID", "g.a0002AieCbLVsfKS0ZAHUve3jN8rXgDlSmCNHnwXo3prTll-PBLKjIDUyrUbSpbl0pxcTAAH_QACgYKAZsSARESFQHGX2MiTqLS6F3-JK2jYmHyGpL0mxoVAUF8yKoz_MWDiSeZ_5humy1994Cv0076");
        Cookie cookie11 = new Cookie("expires", "2025-12-03T18%3A46%3A37.237Z");
        Cookie cookie12 = new Cookie("token", "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VyTmFtZSI6InVzZXJuYW1lIiwicGFzc3dvcmQiOiJQYXNzd29yZDEyMyEiLCJpYXQiOjE3NjQxODI3OTd9.Jlv_WUvdGeP4Y5ihU5_tW8yUjWcFQD0-3N5gf2PuOGE");
        Cookie cookie13 = new Cookie("userID", "fffd341f-a15f-43ac-8012-5b3301fbbe17");
        Cookie cookie14 = new Cookie("userName", "userName");

        driver.manage().addCookie(cookie1);
        driver.manage().addCookie(cookie2);
        driver.manage().addCookie(cookie3);
        driver.manage().addCookie(cookie4);
        driver.manage().addCookie(cookie5);
        driver.manage().addCookie(cookie6);
        driver.manage().addCookie(cookie7);
        driver.manage().addCookie(cookie8);
        driver.manage().addCookie(cookie9);
        driver.manage().addCookie(cookie10);
        driver.manage().addCookie(cookie11);
        driver.manage().addCookie(cookie12);
        driver.manage().addCookie(cookie13);
        driver.manage().addCookie(cookie14);

    }

    @Test
    public void userIsLoggedIn() {

        driver.navigate().to("https://demoqa.com/profile");

        String expectedUsername = "userName";
        WebElement userNameValue = driver.findElement(By.id("userName-value"));

        Assert.assertTrue(userNameValue.isDisplayed());
        Assert.assertEquals(userNameValue.getText(), expectedUsername);

    }

    @Test
    public void userIsLoggedOut() {

        driver.navigate().to("https://demoqa.com/profile");

        driver.manage().deleteAllCookies();

        driver.navigate().refresh();

        WebElement notLoggedInMessage = driver.findElement(By.id("notLoggin-label"));
        Assert.assertTrue(notLoggedInMessage.isDisplayed());

    }

    @AfterMethod
    public void clearData(){
        driver.manage().deleteAllCookies();
    }

    @AfterClass
    public void tearDown(){
        driver.quit();
    }


}
