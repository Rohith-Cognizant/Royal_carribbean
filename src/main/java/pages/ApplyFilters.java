package pages;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utility.ObjectReader;

public class ApplyFilters {
	
	//Declaring the Web Driver and Object Reader classes
	WebDriver driver;
	ObjectReader reader;
	
	//Constructor to assign the driver and crate an object for Object Reader class
	public ApplyFilters(WebDriver driver) throws IOException {
		this.driver=driver;
		reader=new ObjectReader();
	}
	
	//Locating the address of Cruise Dates filter button from reader class
	public WebElement getCruiseDatesButton() {
		WebElement cruise_date=driver.findElement(By.xpath(reader.getCruiseFilterButtonLocation()));
		return cruise_date;
	}
	
	//Retrieving the list of all Months from the Year Box from reader class 
	public List<WebElement> getMonthsList() {
		List<WebElement> monthsList=driver.findElements(By.xpath(reader.getMonthsListLocation()));
		return monthsList;
	}
	
	//Finding the location of Apply Now button from reader class
	public WebElement getApplyButton() {
		WebElement applynowBtn=driver.findElement(By.xpath(reader.getApplyNowButton()));
		return applynowBtn;
	}
	
	//Locating the address of Departure Ports filter button from reader class
	public WebElement getPortsButton() {
		WebElement ports_btn=driver.findElement(By.xpath(reader.getDeparturePortButtonLocation()));
		return ports_btn;
	}
	
	//Retrieving the List of all Departure ports from reader class
	public List<WebElement> getDeparturePortsList(){
		List<WebElement> ports_list=driver.findElements(By.xpath(reader.getDeparturePortLocation()));
		return ports_list;
	}
	
	//Locating the address of Destination filter button from reader class
	public WebElement getDestinationButton() {
		WebElement destination_btn=driver.findElement(By.xpath(reader.getDestinationButtonLocation()));
		return destination_btn;
	}
	
	//Retrieving the List of all Destinations  from reader class
	public List<WebElement> getDestinationList(){
		List<WebElement> destination_list=driver.findElements(By.xpath(reader.getDestinationListLocation()));
		return destination_list;
	}
	
	//Finding the location of Number of Nights filter button from reader class
	public WebElement getNoOfNightsButton() {
		WebElement nights_btn=driver.findElement(By.xpath(reader.getNoOfNightsButtonLocation()));
		return nights_btn;
	}
	
	//Retrieving the List of all available options in Number of Nights filter
	public List<WebElement> getNightsList(){
		List<WebElement> nights_list=driver.findElements(By.xpath(reader.getNightsListLocation()));
		return nights_list;
	}
	
	//Locating the address of Sort By button from reader class
	public WebElement getSortByButton() {
		WebElement sort_btn=driver.findElement(By.xpath(reader.getSortByButtonLocation()));
		return sort_btn;
	}
	
	//Locating the address of Low to High button from reader class
	public WebElement getLowToHighButton() {
		WebElement low_to_high=driver.findElement(By.xpath(reader.getLowToHighButtonLocation()));
		return low_to_high;
	}
	
	//Retrieving the List of all the final results 
	public List<WebElement> getSearchResults(){
		String results_path="(//div[@id='cruise-results-wrapper']//div[@class='CruiseCard-styles__CruiseCardBase-sc-c980be92-0 RefinedCruiseCard-styles__RefinedCruiseCardBase-sc-bea9a8e7-0 iirDCV eUxNjV'])";
		List<WebElement> results_list=driver.findElements(By.xpath(results_path));
		return results_list;
	}
	
	
}
