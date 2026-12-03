package assignment1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Xpath_selector {

	public static void main(String[] args) {
		WebDriverManager.edgedriver().setup();
		 WebDriver driver =new EdgeDriver();
		 driver.get("https://katalon-demo-cura.herokuapp.com/");
		 
		 driver.findElement(By.xpath("//a[@id='btn-make-appointment']"));
		 driver.findElement(By.xpath("//a[contain(@id='appointment')]"));;
		 

	}

}
