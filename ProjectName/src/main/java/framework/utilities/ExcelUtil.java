package framework.utilities;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.InputStream;

public class ExcelUtil {
    public static Workbook getWorkbook(String resourcePath) {
        try (InputStream is = ExcelUtil.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (is != null) {
                return WorkbookFactory.create(is);
            }
        } catch (Exception e) {
            // ...existing code...
        }
        return null;
    }
}
