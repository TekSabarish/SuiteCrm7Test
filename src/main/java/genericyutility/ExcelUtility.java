package genericyutility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility 
{   
    public String getDataFromExcel(String sheetName, int RowNum, int celNum)
            throws EncryptedDocumentException, IOException
    {
        FileInputStream fis = new FileInputStream("./CRmData/suitecrm7.testscriptdata.xlsx");
        Workbook wb = WorkbookFactory.create(fis);

        String data = wb.getSheet(sheetName)
                        .getRow(RowNum)
                        .getCell(celNum)
                        .getStringCellValue();

        return data;
    }

    public int getRowcount(String sheetName)
            throws EncryptedDocumentException, IOException
    {
        FileInputStream fis = new FileInputStream("./CRmData/suitecrm7.testscriptdata.xlsx");
        Workbook wb = WorkbookFactory.create(fis);

        int rowCount = wb.getSheet(sheetName).getLastRowNum();
        return rowCount;
    }

    public void setDataintoExcel(String sheetName, int rowNum, int celNum, String data)
            throws EncryptedDocumentException, IOException
    {
        FileInputStream fis = new FileInputStream("C:\\Users\\Sabarish S\\OneDrive\\Desktop\\suitecrm\\suitecrm7.testscriptdata.xlsx");
        Workbook wb = WorkbookFactory.create(fis);

        wb.getSheet(sheetName)
          .getRow(rowNum)
          .createCell(celNum)
          .setCellValue(data);

        FileOutputStream fos = new FileOutputStream("C:\\Users\\Sabarish S\\OneDrive\\Desktop\\suitecrm\\suitecrm7.testscriptdata.xlsx");
        wb.write(fos);
        wb.close();
    }
}
 
