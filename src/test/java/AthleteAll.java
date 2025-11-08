import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class AthleteAll {

    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://www.worldaquatics.com/athletes?gender=&discipline=&nationality=IND&name=");
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            Wait<WebDriver> wait = new FluentWait<>(driver)
                    .withTimeout(Duration.ofSeconds(30))
                    .pollingEvery(Duration.ofSeconds(5))
                    .ignoring(NoSuchElementException.class);

            WebElement webtable = driver.findElement(By.xpath("//table[@class='athlete-table__table']/tbody"));
            List<WebElement> rows = webtable.findElements(By.tagName("tr"));
            System.out.println(" Total Athletes Found: " + rows.size());

            int count = 1;
            for (WebElement row : rows) {
                List<WebElement> cols = row.findElements(By.tagName("td"));
                if (cols.size() >= 5) { 
                    String country = cols.get(0).getText().trim();
                    String name = cols.get(1).getText().trim();
                    String gender = cols.get(2).getText().trim();
                    String dob = cols.get(3).getText().trim();
                    String discipline = cols.get(4).getText().trim();

                    System.out.println("---- Athlete " + count++ + " ----");
                    System.out.println("Country: " + country);
                    System.out.println("Name: " + name);
                    System.out.println("Gender: " + gender);
                    System.out.println("DOB: " + dob);
                    System.out.println("Discipline: " + discipline);
                    System.out.println();
                } else {
                    System.out.println(" Skipping row due to unexpected column count: " + cols.size());
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
