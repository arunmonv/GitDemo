import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v142.network.Network;
import org.openqa.selenium.devtools.v142.network.model.Headers;

public class herokuapp {

	public herokuapp() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/");
		driver.findElement(By.cssSelector("a[href=\"/abtest\"]")).click();
		driver.navigate().back();
		driver.findElement(By.cssSelector("a[href='/add_remove_elements/']")).click();
		driver.findElement(By.cssSelector("button[onclick='addElement()']")).click();
		Boolean deleteButton= driver.findElements(By.cssSelector("button[onclick='deleteElement()']")).size()>0;
		System.out.println(deleteButton);
		driver.findElement(By.cssSelector("button[onclick='deleteElement()']")).click();
		deleteButton= driver.findElements(By.cssSelector("button[onclick='deleteElement()']")).size()>0;
		System.out.println(deleteButton);
		driver.navigate().back();
		driver.findElement(By.cssSelector("a[href='/basic_auth']")).click();
		DevTools devTools = ((ChromeDriver)driver).getDevTools();
		devTools.createSession();
		devTools.send(Network.enable(Optional.empty(), Optional.empty(), Optional.empty(),  Optional.empty(),  Optional.empty()));
		String auth ="admin:admin";
		String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes());
		devTools.send(Network.setExtraHTTPHeaders(new Headers(Map.of("Authorization","Basic "+ encodedAuth))));
		driver.get("https://the-internet.herokuapp.com/basic_auth");
		driver.navigate().back();
		driver.findElement(By.cssSelector("a[href='/broken_images']")).click();
		List<WebElement> images =driver.findElements(By.cssSelector(".example img"));
		for(WebElement img : images) {
			boolean isImageLoaded = (Boolean)((JavascriptExecutor) driver).executeScript("return arguments[0].complete && arguments[0].naturalWidth>0", img);
			String imgSrc = img.getAttribute("src");
			if(!isImageLoaded) {
				System.out.println("Broken Image " + imgSrc);
			}
			else {
				System.out.println("Loaded Image " + imgSrc);
			}
		}
	}

}
