package assignment1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CSS_selectors {

	public static void main(String[] args) {
		WebDriverManager.edgedriver().setup();
		 WebDriver driver =new EdgeDriver();
		 driver.get("https://katalon-demo-cura.herokuapp.com/");
		 driver.findElement(By.cssSelector("button"));//selector using tag
		 driver.findElement(By.cssSelector("#txt-username")).sendKeys("John Doe");
		 driver.findElement(By.cssSelector(".btn-dark")).click();

	}

}
