package utilities;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.xssf.usermodel.*;

public class ExcelReader {

    public static List<String> getProductData(String path) throws Exception {

        FileInputStream fis = new FileInputStream(path);

        XSSFWorkbook workbook = new XSSFWorkbook(fis);
        XSSFSheet sheet = workbook.getSheetAt(0);

        int rows = sheet.getPhysicalNumberOfRows();

        List<String> products = new ArrayList<>();

        for(int i = 1; i < rows; i++) {

            XSSFRow row = sheet.getRow(i);

            if(row == null || row.getCell(0) == null) {
                continue;
            }

            String product = row.getCell(0).getStringCellValue();
            products.add(product);
        }

        workbook.close();
        fis.close();

        return products;
    }
}
