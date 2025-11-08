import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Selectclass {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\vinot\\\\Downloads\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");		
		ChromeOptions co = new ChromeOptions();
		co.setBinary("C:\\Users\\vinot\\Downloads\\chrome-win64\\chrome-win64\\chrome.exe");
		WebDriver driver = new ChromeDriver(co);
		
		driver.get("https://www.w3schools.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		 driver.findElement(By.xpath("//a[@title='Tutorials and References']")).click();

		String findElement = driver.findElement(By.xpath("//div[@data-name='react']/a/span[text()='Learn']/following-sibling::text()[contains(.,'React')]")).getText();
		System.out.println(findElement);

//		driver.get("https://www.wikipedia.org/");
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
//		List<WebElement> findElement = driver.findElements(By.xpath("//nav[@class='central-featured']/descendant::div/child::a/strong"));
//
//		Thread.sleep(10000);
//		for (WebElement total : findElement) {
//			String text = total.getText();
//			System.out.println(text);
//
//		
//
//	}
	}
}
