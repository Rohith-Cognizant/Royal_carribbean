package testcases;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import pages.ApplyFilters;
import pages.Booking;
import pages.LandingPage;
import pages.SearchItem;
import pages.SearchPage;
import utility.ExtentReport;
import utility.ObjectReader;
import utility.Screenshots;
import webDrivers.DriverSetup;

public class newTest {
		
	ObjectReader reader;
	LandingPage lp;
	WebDriver driver;
	DriverSetup setup;
	SearchPage search;
	SearchItem item;
	Booking book;
	ApplyFilters filters;
	WebDriverWait shortWait;
	Screenshots screenshot;
	ExtentReport report;
	ExtentReports exreport;
	
	@BeforeClass
	public void createDriver() throws IOException {
		setup = new DriverSetup();
		reader = new ObjectReader();
		driver = setup.launchChrome();
		System.out.println("Browser Opened..");
		
		driver.get(reader.baseUrl());
		driver.manage().window().maximize();
		shortWait = new WebDriverWait(driver, Duration.ofSeconds(20));
		report = new ExtentReport();
		screenshot = new Screenshots(driver);
		exreport = report.reportGenerator();
	}
	
	@Test(priority=1)
	public void titleVerification() throws IOException {
		lp = new LandingPage(driver);
		String actTitle = lp.actualLandingPageTitle();
		String expTitle = reader.getLandingPageTitle().trim();
		ExtentTest titleverify = exreport.createTest("Title Verification Testcase");
		
		try {
			Assert.assertEquals(actTitle, expTitle, "Title mismatch!");
			
			String path = screenshot.takeScreenshot("Title_page_pass");
			titleverify.addScreenCaptureFromPath(path);
			titleverify.pass("Title verified successfully");
			Reporter.log("Landing page loaded successfully");
		}
		catch(AssertionError e) {
			String path = screenshot.takeScreenshot("Title_page_fail");
			titleverify.addScreenCaptureFromPath(path);
			titleverify.fail("Title verification failed: " + e.getMessage());
			//Rethrowing the error so TestNG marks it as FAILED
			throw e; 
		}
	}

	@Test(dependsOnMethods = {"titleVerification"})
	public void handlePopup() throws IOException {
		ExtentTest popupLog = exreport.createTest("Popup Handling Testcase");
		try {
			// Using a slightly shorter wait for the optional popup
			WebDriverWait popupWait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement closeBtn = popupWait.until(ExpectedConditions.elementToBeClickable(By.className("notification-banner__section-close")));
			
			closeBtn.click();
			popupLog.pass("Popup detected and closed.");
			Reporter.log("Popup detected and closed");
		}
		catch(Exception e) {
			// IMPROVEMENT: Since popups are often random, we log it as info rather than a failure
			popupLog.info("No popup appeared within timeout. Continuing test.");
			System.out.println("No popup detected.");
		}
	}
	
	@Test(dependsOnMethods = {"handlePopup"})
	public void searchButtonValidation() throws IOException, InterruptedException {
		search = new SearchPage(driver);
		reader = new ObjectReader();
		ExtentTest searchLog = exreport.createTest("Search Button Validation");

		try {
			Thread.sleep(1500); // Small pause for stability
			WebElement submitBtn = shortWait.until(ExpectedConditions.elementToBeClickable(By.xpath(reader.getSearchButtonLocation())));
			Assert.assertTrue(submitBtn.isDisplayed(), "Search button not displayed");
			
			submitBtn.click();
			
			String path = screenshot.takeScreenshot("search_button_pass");
			searchLog.addScreenCaptureFromPath(path);
			searchLog.pass("Search button validated and clicked");
		}
		catch(Exception | AssertionError e){
			String path = screenshot.takeScreenshot("search_button_fail");
			searchLog.addScreenCaptureFromPath(path);
			searchLog.fail("Search button interaction failed: " + e.getMessage());
			throw e; 
		}
	}
	
	@Test(dependsOnMethods = {"searchButtonValidation"})
	public void searchItem() throws IOException, InterruptedException {
		item = new SearchItem(driver);
		ExtentTest itemLog = exreport.createTest("Search Item Verification");

		try {
			Thread.sleep(3000);
			WebElement box = item.getSearchBoxLocation();
			shortWait.until(ExpectedConditions.visibilityOf(box));
			
			box.sendKeys(item.getSearchItem());
			Thread.sleep(2000);
			
			Actions action = new Actions(driver);
			action.sendKeys(box, Keys.ENTER).perform();
			
			String path = screenshot.takeScreenshot("search_item_pass");
			itemLog.addScreenCaptureFromPath(path);
			itemLog.pass("Item searched successfully");
		}
		catch(Exception e) {
			String path = screenshot.takeScreenshot("search_item_fail");
			itemLog.addScreenCaptureFromPath(path);
			itemLog.fail("Search item interaction failed: " + e.getMessage());
			throw e;
		}
	}
	
	@Test(dependsOnMethods = "searchItem")
	public void selectSearchResult() throws IOException, InterruptedException {
		item = new SearchItem(driver);
		reader = new ObjectReader();
		ExtentTest resultLog = exreport.createTest("Select Search Result");

		try {
			Thread.sleep(3000);
			WebElement result = item.selectSearchResult();
			shortWait.until(ExpectedConditions.elementToBeClickable(result));
			
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", result);
			Thread.sleep(2000);
			
			String path = screenshot.takeScreenshot("search_results_pass");
			resultLog.addScreenCaptureFromPath(path);
			result.click();
			resultLog.pass("Search result selected successfully");
		}
		catch(Exception e) {
			String path = screenshot.takeScreenshot("search_result_failed");
			resultLog.addScreenCaptureFromPath(path);
			resultLog.fail("Failed to select search result: " + e.getMessage());
			throw e;
		}
	}
	
	@Test(dependsOnMethods = {"selectSearchResult"})
	public void clickShopNowButton() throws IOException, InterruptedException {
		book = new Booking(driver);
		ExtentTest shopLog = exreport.createTest("Shop Now Button Verification");

		try {
			Thread.sleep(3000);
			WebElement shopBtn = book.getShopButtonLocation();
			shortWait.until(ExpectedConditions.elementToBeClickable(shopBtn));
			
			String path = screenshot.takeScreenshot("shopnow_button_pass");
			shopLog.addScreenCaptureFromPath(path);
			shopBtn.click();
			shopLog.pass("Shop Now button clicked");
		}
		catch(Exception e) {
			String path = screenshot.takeScreenshot("shopnow_button_fail");
			shopLog.addScreenCaptureFromPath(path);
			shopLog.fail("Shop Now button failed: " + e.getMessage());
			throw e;
		}
	}

	@Test(dependsOnMethods = {"clickShopNowButton"})
	public void applyFilters() throws IOException, InterruptedException {
		filters = new ApplyFilters(driver);
		ExtentTest filterLog = exreport.createTest("Apply Filter Button Verification");

		try {
			Thread.sleep(2000);
			WebElement dateBtn = filters.getCruiseDatesButton();
			shortWait.until(ExpectedConditions.elementToBeClickable(dateBtn));
			dateBtn.click();
			
			String path = screenshot.takeScreenshot("cruise_date_filter_pass");
			filterLog.addScreenCaptureFromPath(path);
			filterLog.pass("Cruise dates filter opened");
		}
		catch(Exception e) {
			String path = screenshot.takeScreenshot("cruise_date_filter_fail");
			filterLog.addScreenCaptureFromPath(path);
			filterLog.fail("Could not open filters: " + e.getMessage());
			throw e;
		}
	}
	
	@Test(dependsOnMethods = {"applyFilters"})
	public void selectNextFourMonths() throws IOException, InterruptedException {
		filters = new ApplyFilters(driver);
		ExtentTest monthLog = exreport.createTest("Months Selection Verification");
		int selected = 0;

		try {
			Thread.sleep(2000);
			List<WebElement> allMonths = filters.getMonthsList();
			
			for(WebElement month : allMonths) {
				if(month.isEnabled()) {
					JavascriptExecutor js = (JavascriptExecutor) driver;
					js.executeScript("arguments[0].scrollIntoView(true);arguments[0].click()", month);
					selected++;
					if(selected == 4) break;
				}
			}
			Assert.assertEquals(selected, 4, "Could not find 4 enabled months");
			
			String path = screenshot.takeScreenshot("months_selection_pass");
			monthLog.addScreenCaptureFromPath(path);
			filters.getApplyButton().click();
			monthLog.pass("Selected 4 months successfully");
		}
		catch(Exception | AssertionError e) {
			String path = screenshot.takeScreenshot("months_selection_fail");
			monthLog.addScreenCaptureFromPath(path);
			monthLog.fail("Month selection failed: " + e.getMessage());
			throw e;
		}
	}

	@Test(dependsOnMethods = {"selectNextFourMonths"})
	public void selectDeparturePort() throws IOException, InterruptedException {
		filters = new ApplyFilters(driver);
		ExtentTest portLog = exreport.createTest("Departure Port Selection");

		try {
			filters.getPortsButton().click();
			Thread.sleep(2000);
			List<WebElement> ports = filters.getDeparturePortsList();
			
			boolean portSelected = false;
			for(WebElement port : ports) {
				if(port.isEnabled()) {
					JavascriptExecutor js = (JavascriptExecutor) driver;
					js.executeScript("arguments[0].scrollIntoView(true);arguments[0].click()", port);
					portSelected = true;
					break;
				}
			}
			Assert.assertTrue(portSelected, "No departure port selected");
			
			String path = screenshot.takeScreenshot("departure_port_pass");
			portLog.addScreenCaptureFromPath(path);
			filters.getApplyButton().click();
			portLog.pass("Departure port selected");
		}
		catch(Exception | AssertionError e) {
			String path = screenshot.takeScreenshot("departure_port_fail");
			portLog.addScreenCaptureFromPath(path);
			portLog.fail("Port selection failed: " + e.getMessage());
			throw e;
		}
	}
	
	@Test(dependsOnMethods = {"selectDeparturePort"})
	public void selectDestinationPort() throws IOException, InterruptedException {
		filters = new ApplyFilters(driver);
		ExtentTest destLog = exreport.createTest("Destination Port Selection");

		try {
			filters.getDestinationButton().click();
			Thread.sleep(2000);
			List<WebElement> destinations = filters.getDeparturePortsList();
			
			boolean destSelected = false;
			// Starting from index 3 as per original logic
			for(int i = 3; i < destinations.size(); i++) {
				WebElement current = destinations.get(i);
				if(current.isEnabled()) {
					JavascriptExecutor js = (JavascriptExecutor) driver;
					js.executeScript("arguments[0].scrollIntoView(true);arguments[0].click()", current);
					destSelected = true;
					break;
				}
			}
			Assert.assertTrue(destSelected, "No destination selected");
			
			String path = screenshot.takeScreenshot("destination_pass");
			destLog.addScreenCaptureFromPath(path);
			filters.getApplyButton().click();
			destLog.pass("Destination selected");
		}
		catch(Exception | AssertionError e) {
			String path = screenshot.takeScreenshot("destination_fail");
			destLog.addScreenCaptureFromPath(path);
			destLog.fail("Destination selection failed: " + e.getMessage());
			throw e;
		}
	}
	
	@Test(dependsOnMethods = {"selectDestinationPort"})
	public void selectNoOfNights() throws IOException, InterruptedException {
		filters = new ApplyFilters(driver);
		ExtentTest nightLog = exreport.createTest("Nights Filter Verification");

		try {
			filters.getNoOfNightsButton().click();
			Thread.sleep(2000);
			List<WebElement> nights = filters.getDeparturePortsList();
			
			boolean nightSelected = false;
			for(int i = 0; i < nights.size(); i++) {
				if(nights.get(i).isEnabled()) {
					JavascriptExecutor js = (JavascriptExecutor) driver;
					js.executeScript("arguments[0].scrollIntoView(true);arguments[0].click()", nights.get(i));
					nightSelected = true;
					break;
				}
			}
			Assert.assertTrue(nightSelected, "No night duration selected");
			
			String path = screenshot.takeScreenshot("nights_pass");
			nightLog.addScreenCaptureFromPath(path);
			filters.getApplyButton().click();
			nightLog.pass("Number of nights selected");
		}
		catch(Exception | AssertionError e) {
			String path = screenshot.takeScreenshot("nights_fail");
			nightLog.addScreenCaptureFromPath(path);
			nightLog.fail("Nights selection failed: " + e.getMessage());
			throw e;
		}
	}
	
	@Test(dependsOnMethods = {"selectNoOfNights"})
	public void sortItemsLowToHigh() throws IOException, InterruptedException {
		filters = new ApplyFilters(driver);
		ExtentTest sortLog = exreport.createTest("Sort Results Verification");

		try {
			WebElement sortBtn = filters.getSortByButton();
			shortWait.until(ExpectedConditions.elementToBeClickable(sortBtn));
			sortBtn.click();
			Thread.sleep(1500);
			
			WebElement lowToHigh = filters.getLowToHighButton();
			lowToHigh.click();
			
			String path = screenshot.takeScreenshot("sort_pass");
			sortLog.addScreenCaptureFromPath(path);
			sortLog.pass("Sorted low to high successfully");
		}
		catch(Exception e) {
			String path = screenshot.takeScreenshot("sort_fail");
			sortLog.addScreenCaptureFromPath(path);
			sortLog.fail("Sort failed: " + e.getMessage());
			throw e;
		}
	}
	
	@Test(dependsOnMethods = {"sortItemsLowToHigh"})
	public void displaySearchResultsCount() throws IOException, InterruptedException {
		ExtentTest finalLog = exreport.createTest("Display Results Count");

		try {
			Thread.sleep(3000);
			WebElement results = shortWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(reader.getResultsCount())));
			
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(0,250)");
			
			String resultsCount = results.getText();
			String path = screenshot.takeScreenshot("display_results_pass");
			finalLog.addScreenCaptureFromPath(path);
			finalLog.pass("Final results displayed: " + resultsCount);
			System.out.println("Number of Cruise Search results: " + resultsCount);
		}
		catch(Exception e) {
			String path = screenshot.takeScreenshot("display_results_fail");
			finalLog.addScreenCaptureFromPath(path);
			finalLog.fail("Failed to display count: " + e.getMessage());
			throw e;
		}
	}
	
	@AfterClass
	public void closeDriver() {
		if (exreport != null) exreport.flush();
		if (driver != null) driver.quit();
	}
}