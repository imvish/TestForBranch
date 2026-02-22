package framework.constants;

import java.nio.file.Path;
import java.nio.file.Paths;

public class FrameworkConstants {
    public static final Path PROJECT_ROOT = Paths.get(System.getProperty("user.dir"));
    public static final Path REPORTS_DIR = PROJECT_ROOT.resolve("reports");
    public static final Path SCREENSHOTS_DIR = PROJECT_ROOT.resolve("screenshots");
}
