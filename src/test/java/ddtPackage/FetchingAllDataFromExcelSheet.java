package ddtPackage;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class FetchingAllDataFromExcelSheet
{
    public static void main(String[] args)
    {
        try
        {
            FileInputStream fis = new FileInputStream("./src/test/resources/TestDataFolder/CuraHealthCareReportSheet.xlsx");

            Workbook wb = WorkbookFactory.create(fis);

            Sheet sheet = wb.getSheet("ReportSheet");

            int rowNum = sheet.getLastRowNum();

            int cellNum= sheet.getRow(0).getLastCellNum();

            for(int r=1;r<=rowNum;r++)
            {
                Row row = sheet.getRow(r);

                for(int c=0; c<cellNum;c++)
                {
                    System.out.print(row.getCell(c).toString()+" ");
                }

                System.out.println();
            }

            Row secondRow = sheet.getRow(1);

//            Cell newCell = secondRow.createCell(2);
//
//            newCell.setCellValue("DemoText");

            Cell oldCell = secondRow.getCell(1);

            oldCell.setCellValue("New Overridden Data");

            FileOutputStream fos = new FileOutputStream("./src/test/resources/TestDataFolder/CuraHealthCareReportSheet.xlsx");

            wb.write(fos);

            wb.close();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}
