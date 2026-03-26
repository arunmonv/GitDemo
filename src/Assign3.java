import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Assign3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		WebDriverWait w= new WebDriverWait(driver,Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		driver.findElement(By.id("username")).sendKeys("rahulshettyacademy");
		driver.findElement(By.id("password")).sendKeys("Learning@830$3mK2");
		driver.findElement(By.cssSelector("input[value='user']")).click();
		w.until(ExpectedConditions.visibilityOfElementLocated(By.id("okayBtn")));
		driver.findElement(By.id("okayBtn")).click();
		WebElement SdropDown = driver.findElement(By.cssSelector("select[class='form-control']"));
		Select dropDown = new Select(SdropDown);
		dropDown.selectByIndex(0);
		driver.findElement(By.id("terms")).click();
		driver.findElement(By.id("signInBtn")).click();
		w.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//a[@class='nav-link btn btn-primary']")));
		String[] itemList = {"iphone","Samsung","Nokia","Blackberry"};
		shop(driver,itemList);
	}
	public static void shop(WebDriver driver, String[] itemList) {
		int j=0;
	List<WebElement> products = driver.findElements(By.className("card-title"));
	for(int i=0; i < products.size() ; i++) {
		String[] productName = products.get(i).getText().split(" ");
		String fName = productName[0].trim();
		List productList = Arrays.asList(itemList);
		if(productList.contains(fName) ) {
			driver.findElements(By.xpath("//div[@class='card-footer']/button")).get(i).click();
			if(j==itemList.length) {
				break;
			}
		}
	}
	driver.findElement(By.xpath("//a[@class='nav-link btn btn-primary']")).click();
	}
}
