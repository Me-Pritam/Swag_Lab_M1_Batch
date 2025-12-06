package ddtPackage;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class CreatingNewRow
{
    public static void main(String[] args) {

        try
        {
            FileInputStream fis = new FileInputStream("./src/test/resources/TestDataFolder/CuraHealthCareReportSheet.xlsx") ;

            Workbook wb= WorkbookFactory.create(fis);

//            Sheet sheet = wb.getSheet("ReportSheet");
//
//            Row newRow = sheet.createRow(11);

//            newRow.createCell(0).setCellValue("11-01-25");
//
//            newRow.createCell(1).setCellValue("New Demo Data");

//            wb.createSheet("ReportSheet2");

            Sheet newSheet = wb.getSheet("ReportSheet2");

            Row newRow= newSheet.createRow(0);

            newRow.createCell(0).setCellValue("Demo1");

            newRow.createCell(1).setCellValue("Demo2");

            FileOutputStream fos = new FileOutputStream("./src/test/resources/TestDataFolder/CuraHealthCareReportSheet.xlsx");

            wb.write(fos);


        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

    }
}
