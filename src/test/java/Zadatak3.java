import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class Zadatak3 {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.navigate().to("https://www.bing.com/");
        Thread.sleep(5000);
        driver.findElement(By.xpath("/html/body/div[1]/div[1]/div/div[2]/div[2]/div[1]/a")).click();
        Thread.sleep(4000);
        driver.findElement(By.xpath("/html/body/div[2]/div/div[3]/div[2]/form/div[1]/div/textarea")).sendKeys("Wikipedia");
        Thread.sleep(2000);
        driver.findElement(By.xpath("/html/body/div[2]/div/div[3]/div[2]/form/div[1]/div/textarea")).sendKeys(Keys.ENTER);
        Thread.sleep(4000);
        driver.findElement(By.xpath("//*[@id=\"b_results\"]/li[1]/h2/a")).click();
        Thread.sleep(2000);

        ArrayList<String> lista = new ArrayList<>(driver.getWindowHandles());

        for (int i = 0; i< lista.size(); i++) {
            driver.switchTo().window(lista.get(i));
            if (driver.getCurrentUrl().equals("https://en.wikipedia.org/wiki/Main_Page")) {
                driver.switchTo().window(lista.get(i));
            }
        }

        Thread.sleep(3000);
        driver.findElement(By.xpath("/html/body/div[2]/header/div[2]/div/div/div/div/form/div/div/div[1]/input")).sendKeys("Nikola Tesla");
        Thread.sleep(3000);
        driver.findElement(By.xpath("/html/body/div[2]/header/div[2]/div/div/div/div/form/div/div/div[1]/input")).sendKeys(Keys.ENTER);


    }
}
