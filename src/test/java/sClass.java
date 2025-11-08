import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class sClass {

	@SuppressWarnings("deprecation")
	public static void main(String[] args) throws InterruptedException {
		
		
	System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\vinot\\\\Downloads\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");		
	ChromeOptions co = new ChromeOptions();
	co.setBinary("C:\\Users\\vinot\\Downloads\\chrome-win64\\chrome-win64\\chrome.exe");
	WebDriver driver = new ChromeDriver(co);
		driver.get("https://demoqa.com");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,350)", "");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//h5[contains(text(),'Elements')]")).click();
		
		List<WebElement> listofitem = driver.findElements(By.xpath("//ul[@class='menu-list']/li"));
		for (int i=0;i<listofitem.size();i++) {
			String text = listofitem.get(i).getText();
			System.out.println(text);

		}
		driver.findElement(By.xpath("//span[contains(text(),'Text Box')]")).click();
		
		driver.findElement(By.id("userName")).sendKeys("vinoth");
		driver.findElement(By.id("userEmail")).sendKeys("vinothmuthu1610@gmail.com");
		driver.findElement(By.id("currentAddress")).sendKeys("Trichy");
		driver.findElement(By.id("permanentAddress")).sendKeys("Trichy");
		driver.findElement(By.id("submit")).click();

		String fn = driver.findElement(By.id("name")).getText();
		System.out.println("the first name:  "+fn);
		String name = fn.split(":")[1];		
		System.out.println("the first name after split :  "+name);
		Assert.assertEquals(name, "vinoth");

		String em = driver.findElement(By.id("email")).getText();
		System.out.println("the email: "+em);
		String email = em.split(":")[1];
		System.out.println("the email after split : "+email);
		Assert.assertEquals(email, "vinothmuthu1610@gmail.com");

		String ca = driver.findElement(By.xpath("//p[contains(text(),'Current Address :')]")).getText();
		System.out.println("the caddess: "+ca);
		String cadd = ca.split(":")[1];
		System.out.println("the caddess after split: "+cadd);

		Assert.assertEquals(cadd, "Trichy");

		String pa = driver.findElement(By.xpath("//p[contains(text(),'Permananet Address :')]")).getText();
		System.out.println("the paddress: "+pa);
		String padd = pa.split(":")[1];
		System.out.println("the paddress after split : "+padd);
		Assert.assertEquals(padd, "Trichy");

		driver.quit();
	

}
}
