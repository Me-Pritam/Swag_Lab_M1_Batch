package ddtPackage;

import org.apache.poi.ss.usermodel.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.FileInputStream;

public class FetchingDummyDataFromExcel
{
    public static void main(String[] args) {
        try
        {
            FileInputStream fis = new FileInputStream("./src/test/resources/TestDataFolder/CuraHealthCareReportSheet.xlsx") ;

            Workbook wb = WorkbookFactory.create(fis);

            Sheet sheet = wb.getSheet("ReportSheet");

            Row row = sheet.getRow(1);

            Cell cell = row.getCell(1);

            System.out.println(cell.getStringCellValue());


        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}
