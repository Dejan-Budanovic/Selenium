import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium4 {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://duckduckgo.com/");

//        driver.findElement(By.xpath("/html/body/div/div/main/article/div[1]/div[1]/div[1]/header/div[2]/form/div/div/input")).sendKeys("Wikipedia");
//        driver.findElement(By.xpath("/html/body/div/div/main/article/div[1]/div[1]/div[1]/header/div[2]/form/div/div/input")).sendKeys(Keys.ENTER);
        Thread.sleep(3000);
        WebElement searchbox = driver.findElement(By.id("searchbox_input"));
        searchbox.sendKeys("Wikipedia");
        //searchbox.sendKeys(Keys.ENTER);
        WebElement searchbutton = driver.findElement(By.cssSelector("button[type='submit']"));
        //WebElement kakoNapravitiCssLokator = driver.findElement(By.cssSelector("tag[atribut='vrednostAtributa']"));
        //WebElement kakoNapravitiCssodKlase = driver.findElement(By.cssSelector(" .imeKlase.imeDrugeKlase  "));
        searchbutton.click();
        WebElement wikipediaButton = driver.findElement(By.cssSelector("a[data-testid='result-title-a']"));
        Thread.sleep(3000);
        wikipediaButton.click();

        //WebElement element = driver.findElement(By.)

        //FLAKY testovi - nekada prodje, nekada ne.
        //----------------------------------------------
        //LOKATORI

        // ID - jedinstven i stabilan
        // Name - posle ID-a najstabilniji i moze biti jedinstven
        // Class
        // CSS selector
        // Link Text - Retko se pojavljuje. Mora da ima href i tekst unutar href-a
        // Tag - ne koristi se kod pretrage webelementa unutar drugog webelementa
        // Relative xpath - Skracena verzija absolute xpath - dajemo input sa kojom putanjom se zavrsava xpath
        // Absolute xpath - Najnestabilniji jer vrsi pretragu od pocetka i svaka promena u html-u moze da poremeti pretragu




    }
}
