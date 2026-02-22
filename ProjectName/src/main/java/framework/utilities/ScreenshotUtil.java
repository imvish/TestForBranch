package framework.utilities;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

public class ScreenshotUtil {
    public static Path takeScreenshot(WebDriver driver, String name, Path targetDir) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Path dest = targetDir.resolve(name + ".png");
            Files.createDirectories(targetDir);
            Files.copy(src.toPath(), dest);
            return dest;
        } catch (Exception e) {
            return null;
        }
    }
}
