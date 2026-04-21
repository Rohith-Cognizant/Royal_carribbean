package utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ObjectReader {
	private Properties pro;

	public Properties getPro() {
		return pro;
	}

	public void setPro(Properties pro) {
		this.pro = pro;
	}
	
	//Loading the object.properties file
	public ObjectReader() throws IOException {
		pro=new Properties();
		FileInputStream fs=new FileInputStream("C:\\Users\\2480155\\eclipse-workspace\\com.selenium.royal_carrebian.Royal_Caribbean_Alaska-cruises\\src\\main\\resources\\objectRepository\\object.properties");
		pro.load(fs);
	}
	
	//Loading the BaseUrl 
	public String baseUrl() {
		return pro.getProperty("baseUrl");
	}
	
	//Loading the Landing page title
	public String getLandingPageTitle() {
		return pro.getProperty("homePageTitle");
	}
	
	//Retrieving Actual page title
	public String getActualPageTitle() {
		return pro.getProperty("titleLocator");
	}
	
	//Loading Search button location
	public String getSearchButtonLocation() {
		return pro.getProperty("searchLocator");
	}
	
	//Loading the item to search
	public String getSearchItem() {
		return pro.getProperty("searchItem");
	}
	
	//Loading the search box location
	public String getSearchBoxLocation() {
		return pro.getProperty("searchBoxPath");
	}
	
	//Retrieving the results from search
	public String getSearchResult() {
		return pro.getProperty("searchresult");
	}
	
	//Loading the Shop Now button location
	public String getShopNowButtonLocation() {
		return pro.getProperty("shopnow_button");
	}
	
	//Loading the location of Cruise Filter button
	public String getCruiseFilterButtonLocation() {
		return pro.getProperty("crusie_button");
	}
	
	//Loading the location to find all months list in year
	public String getMonthsListLocation() {
		return pro.getProperty("month_list");
	}
	
	//Loading the location of Apply Now button
	public String getApplyNowButton() {
		return pro.getProperty("applyNow_button");
	}
	
	//Loading the List of Departure ports
	public String getDeparturePortLocation() {
		return pro.getProperty("port_list");
	}
	
	//Loading the location of Departure port button 
	public String getDeparturePortButtonLocation() {
		return pro.getProperty("departure_port_button");
	}
	
	//Loading the location of Destination button 
	public String getDestinationButtonLocation() {
		return pro.getProperty("destination_port_button");
	}
	
	//Loading the list of all Destinations
	public String getDestinationListLocation() {
		return pro.getProperty("destination_list");
	}
	
	//Loading the location of Number of Nights Button
	public String getNoOfNightsButtonLocation() {
		return pro.getProperty("no_of_nights_button");
	}
	
	//Loading the list of all Available Nights
	public String getNightsListLocation() {
		return pro.getProperty("nights_list");
	}
	
	//Loading the location of Sort_By button
	public String getSortByButtonLocation() {
		return pro.getProperty("sortby_btn");
	}
	
	//Loading the location of Low to High filter option
	public String getLowToHighButtonLocation() {
		return pro.getProperty("low_to_high");
	}
	
	//Loading the location of search results
	public String getResultsCount() {
		return pro.getProperty("results_count");
	}
	//Loading the path of Screenshot folder
	public String getScreenshotPath() {
		return pro.getProperty("screenshot_path");
	}
}
