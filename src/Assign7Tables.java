import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assign7Tables {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,600)");
		int rSize = driver.findElements(By.cssSelector(".table-display tr")).size();
		System.out.println("Row Size "+rSize);
		int cSize = driver.findElements(By.cssSelector(".table-display tr th")).size();
		System.out.println("Column Size "+cSize);
		String rText = driver.findElement(By.xpath("//table[@class='table-display']//tr[3]")).getText();
		System.out.println(rText);
	}

}
