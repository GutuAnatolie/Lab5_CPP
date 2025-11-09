import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class YouTubeTest {
    public static void main(String[] args) {

        System.setProperty("webdriver.chrome.driver", "D:\\teme\\SEM7\\CPP\\lab5\\untitled1\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://www.youtube.com");

            WebElement searchBox = driver.findElement(By.name("search_query"));
            searchBox.sendKeys("computer");
            searchBox.submit();

            // 3. Verifică dacă antetul YouTube este afișat
            WebElement header = driver.findElement(By.id("logo-icon"));
            if (header.isDisplayed()) {
                System.out.println("Test PASSED: Header YouTube este afișat.");
            } else {
                System.out.println("Test FAILED: Header YouTube nu este afișat.");
            }

        } finally {
            driver.quit();
        }
    }
}
