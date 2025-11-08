import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class googlepageselectdynamicvalue {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.findElement(By.xpath("//textarea[@id='APjFqb']")).sendKeys("selenium python");
		List<WebElement> totaldata = driver.findElements(By.xpath("//ul[@class='G43f7e']//li"));
		Thread.sleep(10000);
		for (WebElement total : totaldata) {
			if (total.getText().trim().equals("selenium python documentation")) {
				total.click();
				break;
			}

		}
	}

}