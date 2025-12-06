package dataproviderPackage;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;

import java.io.FileInputStream;

public class ExcelDataClass
{
    @DataProvider(name = "excelDataSet")
    public Object[][] getExcelValues() throws Exception
    {
        FileInputStream fis = new FileInputStream("./src/test/resources/TestDataFolder/CuraHealthCareReportSheet.xlsx");

        Workbook wb = WorkbookFactory.create(fis);

        Sheet sheet = wb.getSheet("ReportSheet");

        int rowNum = sheet.getLastRowNum();

        int cellNum = sheet.getRow(0).getLastCellNum();

        Object[][] allData = new Object[rowNum][cellNum];

            for (int r=1; r<=rowNum; r++)
        {
            Row newRow = sheet.getRow(r);

            for(int c=0; c<cellNum; c++)
            {
                allData[r-1][c] = newRow.getCell(c).toString();
            }
        }

        return allData;



    }
}
