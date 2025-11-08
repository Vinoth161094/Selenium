import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DynamicWebtable {

	@SuppressWarnings("deprecation")
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\vinot\\\\Downloads\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");		
		ChromeOptions co = new ChromeOptions();
		co.setBinary("C:\\Users\\vinot\\Downloads\\chrome-win64\\chrome-win64\\chrome.exe");
		WebDriver driver = new ChromeDriver(co);
		driver.get("https://demo.guru99.com/test/web-table-element.php");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
			       .withTimeout(Duration.ofSeconds(30))
			       .pollingEvery(Duration.ofSeconds(5))
			       .ignoring(NoSuchElementException.class);
		
        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(30));
          w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@data-name='react']/a")));

	
	 WebElement webtable = driver.findElement(By.xpath("//table[@class='dataTable']/tbody"));

	 List<WebElement> rows = webtable.findElements(By.tagName("tr"));
	 for (int i = 0; i <rows.size(); i++) {
		 List<WebElement> column = rows.get(i).findElements(By.tagName("td"));
		 for (int j = 0; j <column.size(); j++) {
			 String Company = column.get(j).getText();	
			 if(Company.contains(" UCO Bank")) {
				 
				 System.out.println("Group "+column.get(1).getText());
				 System.out.println("Prev Close (Rs) "+column.get(2).getText());
				 System.out.println("current Close (Rs) "+column.get(3).getText());
				 System.out.println("%change "+column.get(4).getText());


			 }
		}
		
	}

	}


}
