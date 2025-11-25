import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class Selenium2 {
    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://google.com/");

//        ArrayList<String> listaTabova = new ArrayList<>(driver.getWindowHandles());
//        System.out.println(listaTabova);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.open()");
        js.executeScript("window.open()");
        js.executeScript("window.open()");
        //driver.switchTo().newWindow(WindowType.TAB);
        driver.navigate().to("https://youtube.com/");

        ArrayList<String> listaTabova = new ArrayList<>(driver.getWindowHandles());
        System.out.println(listaTabova);

        driver.switchTo().window(listaTabova.get(1));
        driver.navigate().to("https://youtube.com/");



        //listaTabova = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(listaTabova.get(2));
        driver.navigate().to("https://joberty.com/");
        driver.switchTo().window(listaTabova.get(3));
        driver.navigate().to("https://linkedin.com/");


        driver.close();
        driver.switchTo().window(listaTabova.get(2));
        driver.close();
        driver.switchTo().window(listaTabova.get(1));
        driver.close();
        //driver.quit();


    }
}
