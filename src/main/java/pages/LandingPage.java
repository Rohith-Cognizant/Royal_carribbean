package pages;

import java.io.IOException;

import org.openqa.selenium.WebDriver;


import utility.ObjectReader;

//Landing page Class
public class LandingPage {
	
		private WebDriver driver;
		ObjectReader obj;
		//Constructor to initialize the driver
		public LandingPage(WebDriver driver) throws IOException {
			this.driver=driver;
			obj=new ObjectReader();
		}
		
		//Landing page title
		public String actualLandingPageTitle() throws IOException {
			String actTitle=driver.getTitle();
			return actTitle;
		}
}
