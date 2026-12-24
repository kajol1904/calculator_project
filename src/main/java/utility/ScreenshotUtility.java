package utility;


import io.qameta.allure.Allure;
import io.qameta.allure.AttachmentOptions;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.ByteArrayInputStream;
import java.io.IOException;

public class ScreenshotUtility {

//    public static void captureScreenshot(WebDriver driver , String scenarioName) throws IOException{
//
//        //code need to update
//        TakesScreenshot t = (TakesScreenshot) driver;
//        File source = t.getScreenshotAs(OutputType.FILE);
//        File dest = new File("path/scenarionName.png");
//        FileUtils.copyFile(source, dest);
//    }

    public static void captureScreenshot(WebDriver driver , String scenarioName) throws IOException{

        try {

            TakesScreenshot t = (TakesScreenshot) driver;
            byte[] screenshot = t.getScreenshotAs(OutputType.BYTES);

            Allure.attachment(scenarioName + " - screenshot ", "image/png",
                    new ByteArrayInputStream(screenshot), AttachmentOptions.withFileExtension("png"));
            System.out.println("Screenshot attached to Allure Report for Scenarios " + scenarioName);
        } catch (Exception e){
            System.err.println(" Failed to attach the Screenshot : " + e.getMessage());

        }
    }
}
