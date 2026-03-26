import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class SortComp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		driver.findElement(By.xpath("//th[normalize-space()='Veg/fruit name']")).click();
		List<WebElement> elements= driver.findElements(By.xpath("//table[@class='table table-bordered']//tr/td[1]"));
		List<String> oList= elements.stream().map(s->s.getText()).collect(Collectors.toList());
		oList.stream().forEach(s->System.out.println(s));
		List<String> sList= oList.stream().sorted().collect(Collectors.toList());
		sList.stream().forEach(s->System.out.println(s));
		Assert.assertTrue(oList.equals(sList));
		List<String> price;
		List<WebElement> rows ;
		do {
			rows= driver.findElements(By.xpath("//table[@class='table table-bordered']//tr/td[1]"));
			price = rows.stream().filter(s->s.getText().contains("Rice")).map(s->getPrice(s)).collect(Collectors.toList());
		if(price.size()<1) {
			driver.findElement(By.cssSelector("[aria-label ='Next']")).click();
		}
	
	}while(price.size()<1);
		price.forEach(a->System.out.println(a));
		
	}

	private static String getPrice(WebElement s) {
		// TODO Auto-generated method stub
		String productPrice =  s.findElement(By.xpath("following-sibling::td[1]")).getText();
		//System.out.println(productPrice);
		return productPrice;
	}

}
