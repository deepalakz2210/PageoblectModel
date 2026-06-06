package utils ;

import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcel{
    public static String[][] readData(String excelFileName) throws IOException {
        XSSFWorkbook wb = new XSSFWorkbook("C:/SeleniumLearning/Automation/pageobjectmodel/src/test/java/utils/Data/"+excelFileName+".xlsx");
        XSSFSheet ws = wb.getSheetAt(0);
        int lastRowNum = ws.getLastRowNum();
        System.out.println(lastRowNum);
        int lastCellNum = ws.getRow(1).getLastCellNum();
        System.out.println(lastCellNum);
        String[][] data = new String[lastRowNum][lastCellNum];
        for(int i=1;i<=lastRowNum;i++){
            for(int j=0;j<lastCellNum;j++){
                String stringCellValue = ws.getRow(i).getCell(j).getStringCellValue();
                //System.out.println(stringCellValue);
                data[i-1][j] = stringCellValue;   
            }
           
        }
        wb.close();
        return data;
        
    }

}
