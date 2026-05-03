import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sample {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.google.com");

        // Enter text in search box
        driver.findElement(By.name("q")).sendKeys("Selenium");

        Thread.sleep(2000); // just to see typing

        // Click search button
        driver.findElement(By.name("btnK")).click();

        Thread.sleep(3000);

        System.out.println("Search executed");

        driver.quit();
    }
}