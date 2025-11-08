import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class staticWebTable {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("http://www.techlistic.com/2017/02/automate-demo-web-table-with-selenium.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		int rowsize = driver.findElements(By.xpath("//table[@id='customers']/tbody/tr")).size();
		System.out.println("total no of rows " + rowsize);

		int columnsize = driver.findElements(By.xpath("//table[@id='customers']/tbody/tr/th")).size();
		System.out.println("total no of column " + columnsize);

		String text = driver.findElement(By.xpath("//table[@id='customers']/tbody/tr[4]/td[1]")).getText();
		System.out.println(text);

		for (int i = 2; i <= rowsize; i++) {
			for (int j = 1; j <= columnsize; j++) {
				String data = driver.findElement(By.xpath("//table[@id='customers']/tbody/tr[" + i + "]/td[" + j + "]"))
						.getText();
				System.out.print(data + "   ");

			}
			System.out.println();

		}
// if  company name is Island Trading then print the corresdonding  contact and country

		for (int i = 2; i <= rowsize; i++) {
			String data = driver.findElement(By.xpath("//table[@id='customers']/tbody/tr[" + i + "]/td[1]")).getText();
			if (data.equals("Island Trading")) {
				String contantname = driver.findElement(By.xpath("//table[@id='customers']/tbody/tr[" + i + "]/td[2]"))
						.getText();
				String countryname = driver.findElement(By.xpath("//table[@id='customers']/tbody/tr[" + i + "]/td[3]"))
						.getText();
				System.out.print("the data are" + "   " + contantname + "  " + countryname);

			}
		}

	}

}
