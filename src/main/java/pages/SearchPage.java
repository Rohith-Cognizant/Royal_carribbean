package pages;

import java.io.IOException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utility.ObjectReader;

public class SearchPage {
		//Initializing the Web Driver and Object Reader classes
		WebDriver driver;
		ObjectReader reader;
		
		//Constructor to assign the driver
		public SearchPage(WebDriver driver) {
			this.driver=driver;
		}
		
		//Method to find the location to pop-up 
		public WebElement handlePopUpNotification() {
			WebElement popup=driver.findElement(By.className("notification-banner__section-close"));
			return popup;
		}
		
		//Method to retrieve the text from the target Search item
		public String searchButtonVerification() throws IOException {
			reader=new ObjectReader();
			WebElement searchBtn=driver.findElement(By.xpath(reader.getSearchButtonLocation()));
			System.out.println(searchBtn.getText());
			return searchBtn.getText();
		}
		
}
