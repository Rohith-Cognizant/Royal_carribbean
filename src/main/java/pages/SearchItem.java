package pages;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utility.ObjectReader;


public class SearchItem {
	
		//Declaring the Web Driver and Object Reader classes
		WebDriver driver;
		ObjectReader reader;
		
		//Constructor to assign the driver and create object for Object Reader class
		public SearchItem(WebDriver driver) throws IOException {
			this.driver=driver;
			reader=new ObjectReader();
		}
		
		//Loading the search item from reader class
		public String getSearchItem() throws IOException {
			return reader.getSearchItem();
		}
		
		//Finding the location of the search box
		public WebElement getSearchBoxLocation() {
			WebElement searchbox=driver.findElement(By.xpath(reader.getSearchBoxLocation()));
			return searchbox;
		}
		
		//Finding the location of required search element
		public WebElement selectSearchResult() {
			WebElement searchresult=driver.findElement(By.xpath(reader.getSearchResult()));
			return searchresult;
		}
	
	
}
