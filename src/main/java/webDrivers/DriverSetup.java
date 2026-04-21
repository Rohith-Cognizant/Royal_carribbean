package webDrivers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

//Driver setup class
public class DriverSetup {
	
	//Initialize WebDriver
	private WebDriver driver;
	
	//Getter method for Driver
	public WebDriver getDriver() {
		return driver;
	}
		
	//Setter method for Driver
	public void setDriver(WebDriver driver) {
		this.driver = driver;
	}
	
	//Initializing the chrome browser
	public WebDriver launchChrome() {
		driver= new ChromeDriver();
		return driver;
	}
	
	//initializing the Edge browser
	public WebDriver launchEdge() {
		driver=new EdgeDriver();
		return driver;
	}
}
