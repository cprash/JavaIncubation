package web.cucumber.utils;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class UserDetailsUtils {
    public static String getUsername() throws IOException, InvalidFormatException {
        List<Map<String, String>> usrData = readConfigExcel();
        return usrData.get(0).get("email");
    }

    public static String getPwd() throws IOException, InvalidFormatException {
        List<Map<String, String>> usrData = readConfigExcel();
        return usrData.get(0).get("password");
    }

    private static List<Map<String, String>> readConfigExcel() throws InvalidFormatException, IOException {
        String excelFilePath = "CucumberWebDriverBDD/src/test/resources/config/config.xlsx";
        String sheetName = "user";
        ExcelReader excelReader = new ExcelReader();
        return excelReader.getData(excelFilePath, sheetName);
    }

}
