package ddtPackage;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class WritingDataFromOneSheetToAnother
{
    public static void main(String[] args) {

        try
        {
            FileInputStream fis = new FileInputStream("./src/test/resources/TestDataFolder/CuraHealthCareReportSheet.xlsx") ;

            Workbook wb= WorkbookFactory.create(fis);

            Sheet firstSheet = wb.getSheet("ReportSheet");

            Sheet secondSheet = wb.getSheet("ReportSheet2");

            int rowCount= firstSheet.getLastRowNum();

            int cellCount = firstSheet.getRow(0).getLastCellNum();

            for(int r=0; r<=rowCount; r++)

            {
                Row firstSheetRow = firstSheet.getRow(r);

                Row secondSheetRow = secondSheet.createRow(r);

                for(int c=0; c<cellCount; c++)
                {
                    String data= firstSheetRow.getCell(c).toString();

                    secondSheetRow.createCell(c).setCellValue(data);
                }
            }

            FileOutputStream fos = new FileOutputStream("./src/test/resources/TestDataFolder/CuraHealthCareReportSheet.xlsx");

            wb.write(fos);
            wb.close();

        } catch (Exception e)
        {
            e.printStackTrace();
        }

    }
}
