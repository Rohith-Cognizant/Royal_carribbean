package utility;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Screenshots {
	private WebDriver driver;
	private ObjectReader reader;
	private File dest;
	
	public Screenshots(WebDriver driver) throws IOException {
		this.driver=driver;
		reader=new ObjectReader();
	}
	
	public String generateScreenshotPath(String testName) {
		String timestamp=LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
		return reader.getScreenshotPath() + testName + "_" + timestamp + ".png";
	}
	
	public String takeScreenshot(String testName) throws IOException {
        TakesScreenshot ts = (TakesScreenshot) driver; // Cast WebDriver to TakesScreenshot to enable screenshot capture
        File srcFile = ts.getScreenshotAs(OutputType.FILE); // Capture the screenshot and store it as a temporary file
        String path = generateScreenshotPath(testName); // Generate the destination file path using the test name
        dest = new File(path); // Create a File object pointing to the destination path
        FileUtils.copyFile(srcFile, dest);
        return path;// Copy the temporary screenshot file to the destination path
    }
}
