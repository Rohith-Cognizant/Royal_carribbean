package pages;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utility.ObjectReader;

public class Booking {
		//Initializing the Web Driver and Object Reader classes
		WebDriver driver;
		ObjectReader reader;
		
		//Constructor to assign the driver and create object for object reader class
		public Booking(WebDriver driver) throws IOException {
			this.driver=driver;
			reader=new ObjectReader();
		}
		
		//Method to locate the location of Shop Now button
		public WebElement getShopButtonLocation() {
			WebElement shopBtn=driver.findElement(By.xpath(reader.getShopNowButtonLocation()));
			return shopBtn;
		}
		
		
}
