import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class GoogleTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.google.com");
    }

    @Test
    public void searchTest() throws InterruptedException {

        driver.findElement(By.name("q")).sendKeys("Selenium");

        Thread.sleep(2000);

        driver.findElement(By.name("btnK")).click();

        Thread.sleep(3000);

        System.out.println("TestNG Search executed");
    }

    @AfterMethod
    public void teardown() {
        driver.quit();
    }
}
