ProjectName

Project skeleton for Selenium + TestNG automation.

Structure:
- src/main/java/framework/... (drivers, utils, config, reports, constants, base)
- src/test/java/tests/... (tests and page objects)
- src/test/resources (config.properties, log4j.xml, testdata)
- testng/*.xml

Open in IntelliJ IDEA and implement framework logic.
```
````

### C:\Users\LENOVO\IdeaProjects\JavaPrograms\ProjectName\src\main\java\framework\base\BaseTest.java
Summary: Base test class to initialize and tear down WebDriver.

<file>
```java
// filepath: C:\Users\LENOVO\IdeaProjects\JavaPrograms\ProjectName\src\main\java\framework\base\BaseTest.java
package framework.base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import framework.driver.DriverFactory;
import framework.config.ConfigReader;

public class BaseTest {
    protected WebDriver driver;
    protected ConfigReader config;

    @BeforeClass
    public void setUp() {
        // ...existing code...
        config = new ConfigReader();
        driver = DriverFactory.createDriver(config.getBrowser());
        // ...existing code...
    }

    @AfterClass
    public void tearDown() {
        // ...existing code...
        if (driver != null) {
            driver.quit();
        }
    }
}
