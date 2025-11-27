import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class Zadatak9dan4 {


    WebDriver driver;
    WebDriverWait wait;

    String user1FirstName = "Petar";
    String user1LastName = "Petrovic";
    String user1Email = "petar@petrovic.com";
    int user1Age = 30;
    int user1Salary = 30000;
    String user1Department = "Justice";


    @BeforeClass
    public void setUp(){
        WebDriverManager.chromedriver().setup();
        driver= new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @BeforeMethod
    public void pageSetUp(){
        driver.navigate().to("https://demoqa.com/");

        List<WebElement> listOfElements = (List<WebElement>) driver.findElements(By.className("card-body"));

        for (int i = 0; i< listOfElements.size(); i++) {
            if (listOfElements.get(i).getText().equals("Elements")) {
                listOfElements.get(i).click();
                break;
            }
        }

        WebElement webTables = driver.findElement(By.id("item-3"));
        webTables.click();

    }

    @Test
    public void registerUser(){
        WebElement addUsewrButton = driver.findElement(By.id("addNewRecordButton"));
        addUsewrButton.click();

        WebElement firstNameInput = driver.findElement(By.id("firstName"));
        firstNameInput.sendKeys(user1FirstName);

        WebElement lastNameInput = driver.findElement(By.id("lastName"));
        lastNameInput.sendKeys(user1LastName);

        WebElement emailInput = driver.findElement(By.id("userEmail"));
        emailInput.sendKeys(user1Email);

        WebElement ageInput = driver.findElement(By.id("age"));
        ageInput.sendKeys(String.valueOf(user1Age));

        WebElement salaryInput = driver.findElement(By.id("salary"));
        salaryInput.sendKeys(String.valueOf(user1Salary));

        WebElement departmentInput = driver.findElement(By.id("department"));
        departmentInput.sendKeys(user1Department);

//        wait.until(ExpectedConditions.
//
//        WebElement submitButton = driver.findElement(By.id("submit"));
//        submitButton.click();





    }
}
