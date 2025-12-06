package testNGPackage;

import dataproviderPackage.ExcelDataClass;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class UsingDataProviderForDataFetching
{
    @Test(dataProvider = "excelDataSet",dataProviderClass = ExcelDataClass.class)
    public void fetchData(String date, String comment)
    {
        Reporter.log("Date ~ "+date+" Comment ~ "+comment,true);
    }
}
