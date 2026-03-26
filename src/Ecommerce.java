import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ecommerce {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		String[] productItems = { "Cucumber", "Beans", "Brinjal" };
		int j = 0;
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		List<WebElement> products = driver.findElements(By.className("product-name"));
		for (int i = 0; i < products.size(); i++) {
			String[] productName = products.get(i).getText().split("-");
			String formattedName = productName[0].trim();
			// format it to get the actual vegetable
			// convert array into array list
			// check the value is present or not
			List productList = Arrays.asList(productItems);
			if (productList.contains(formattedName)) {
				j++;
				driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
				if (j == productItems.length) {
					break;
				}
			}
		}
	}

}
