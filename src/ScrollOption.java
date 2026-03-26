import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class ScrollOption {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,600)");
		Thread.sleep(3000);
		js.executeScript("document.querySelector('.tableFixHead').scrollTop=5000");
		List<WebElement> cValues = driver.findElements(By.cssSelector(".tableFixHead td:nth-child(4)"));
		int sum=0;
		for(int i=0;i<cValues.size();i++) {
			sum=sum + Integer.parseInt((cValues.get(i).getText()));
		}
		System.out.println(sum);
		System.out.println(driver.findElement(By.cssSelector(".totalAmount")).getText());
		int eTotal = Integer.parseInt((driver.findElement(By.cssSelector(".totalAmount")).getText()).split(":")[1].trim());
		//System.out.println(eTotal);
		Assert.assertEquals(sum, eTotal);
	}

}
