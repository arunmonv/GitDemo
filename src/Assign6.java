import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assign6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.findElement(By.id("checkBoxOption2")).click();
		String clName=driver.findElement(By.cssSelector("label[for='benz']")).getText();
		WebElement sDropdown = driver.findElement(By.id("dropdown-class-example")); 
		Select dropdown = new Select(sDropdown);
		dropdown.selectByVisibleText(clName);
		driver.findElement(By.id("name")).sendKeys(clName);
		driver.findElement(By.id("alertbtn")).click();
		String alText = driver.switchTo().alert().getText();
		String textFinal = alText.split(",")[0].split(" ")[1];
		if(clName.contains(textFinal)) {
			System.out.println("Alert Success");
		}
		else {
			System.out.println("Error: String are not equsl");
		}
		//driver.switchTo().alert().accept();
	}

}
