package utils;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.ss.usermodel.*;

public class ExcelReader {

    public static Object[][] getExcelData() throws IOException {

        String path = "src/test/resources/TestData.xlsx";

        FileInputStream fis = new FileInputStream(path);

        XSSFWorkbook workbook = new XSSFWorkbook(fis);

        XSSFSheet sheet = workbook.getSheetAt(0);

        int rowCount = sheet.getPhysicalNumberOfRows();

        Object[][] data = new Object[rowCount - 1][2];

        for (int i = 1; i < rowCount; i++) {

            Row row = sheet.getRow(i);

            data[i - 1][0] = row.getCell(0).getStringCellValue();

            data[i - 1][1] = row.getCell(1).getStringCellValue();
        }

        workbook.close();
        fis.close();

        return data;
    }
}