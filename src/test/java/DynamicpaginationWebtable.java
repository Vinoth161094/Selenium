import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DynamicpaginationWebtable {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.opencart.com/admin/index.php?route=common/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		WebElement uname = driver.findElement(By.id("input-username"));
		uname.sendKeys("demo");

		WebElement pname = driver.findElement(By.id("input-password"));
		pname.sendKeys("demo");

		driver.findElement(By.xpath("//button[@type='submit']")).click();
		driver.findElement(By.xpath("(//button[@type='button'])[3]")).click();

		driver.findElement(By.xpath("//a[contains(text(),' Sales')]")).click();

		driver.findElement(By.xpath("//a[contains(text(),'Orders')]")).click();
		String text = driver.findElement(By.xpath("//div[contains(text(),'Showing 1 to 10 of 370 (37 Pages)')]"))
				.getText();
		System.out.println(text);
		int totalpages = Integer.valueOf(text.substring(text.indexOf("(") + 1, text.indexOf("Pages") - 1));

		System.out.println("total no of pages " + totalpages);
	}

}

// amazon best seller link //div[@id='nav-xshop-container']//following-sibling::div//child::a[contains(text(),'Best Sellers')]
// filpcart by using name click view all button //h2[contains(text(),'End of Season Bestsellers')]//following-sibling::div//a