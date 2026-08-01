package util;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtil {

    public static String captureScreenshot(WebDriver driver, String fileName) {

        File source =
                ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        String path = "Screenshots/" + fileName + ".png";

        try {

            FileUtils.copyFile(source, new File(path));

        } catch (IOException e) {

            e.printStackTrace();
        }

        return path;
    }
}