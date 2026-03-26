import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.findElement(By.className("a-button-text")).click();
		Actions a = new Actions(driver);
		a.moveToElement(driver.findElement(By.cssSelector("nav-link-accountList"))).build().perform();

	}

}
