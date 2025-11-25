import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class Zadatak2 {
    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.navigate().to("https://www.google.com/");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.open()");
        js.executeScript("window,open()");
        js.executeScript("window.open()");
        js.executeScript("window.open()");
        js.executeScript("window.open()");



        ArrayList<String> lista = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(lista.get(1));
        driver.navigate().to("https://www.youtube.com/");
        driver.switchTo().window(lista.get(2));
        driver.navigate().to("https://www.linkedin.com/");
        driver.switchTo().window(lista.get(3));
        driver.navigate().to("https://www.joberty.com/");
        driver.switchTo().window(lista.get(4));
        driver.navigate().to("https://www.google.com/");
        driver.switchTo().window(lista.get(5));
        driver.navigate().to("https:/www/reddit.com/");


//        for (int i = lista.size()-1; i>0; i--) {
//            driver.switchTo().window(lista.get(i));
//            driver.close();
//        }

        for (int i = 0; i< lista.size(); i++) {
            driver.switchTo().window(lista.get(i));
            if (!driver.getCurrentUrl().equals("https://www.google.com/")) {
                driver.close();
            }
        }

//        ArrayList<String> linkovi = new ArrayList<>();
//        linkovi.add("https://youtube.com");
//        linkovi.add("https://linkedin.com");
//        linkovi.add("https://joberty.com");
//        linkovi.add("https://stackoverflow.com");
//        linkovi.add("https://reddit.com");
//
//        for (int i = 0; i>5; i++ ) {
//            js.executeScript("window.open()");
//            driver.switchTo().window(lista.get(i+1));
//            driver.navigate().to(linkovi.get(i));
//        }
//
//        for (int i = lista.size()-1; i>0; i--) {
//            driver.switchTo().window(lista.get(i));
//            driver.close();
//        }




    }
}
