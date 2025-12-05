package hooks;

import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import java.io.File;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import pages.Baseclass;

public class hookClass extends Baseclass {

    @AfterStep
    public void attachScreenshot(Scenario scenario) {
        try {
            if (getDriver() != null) {

                // Check if browser session is alive
                getDriver().getTitle();

                // Take screenshot
                File src = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.FILE);

                // SAVE USING FileUtils 
                String folderPath = "C:/Users/Admin/TestLeaf/swaglabsCucumberreports/Screenshots/";
                File dir = new File(folderPath);
                dir.mkdirs();

                // Clean scenario name for file usage
                String scenarioName = scenario.getName().replaceAll("[^a-zA-Z0-9_-]", "_");

                // Build file name
                String fileName = scenarioName + "_screenshot_" + System.currentTimeMillis() + ".png";

                // Destination file
                File dest = new File(folderPath + fileName);

                // Save screenshot
                FileUtils.copyFile(src, dest);

                // Attach to report
                byte[] fileContent = FileUtils.readFileToByteArray(dest);
                scenario.attach(fileContent, "image/png", fileName);
            }

        } catch (Exception e) {
            System.out.println("Screenshot skipped: Browser already closed → " + e.getMessage());
        }
    }
}