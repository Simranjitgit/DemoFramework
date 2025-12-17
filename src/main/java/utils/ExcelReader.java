package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.*;

public class ExcelReader {

//    Below mlist of rows, where each row is a map of columnName → cellValue.

    public static List<Map<String, String>> getData(String filePath, String sheetName) {
        List<Map<String, String>> dataList = new ArrayList<>();
        try (FileInputStream fis = new FileInputStream(filePath);    // Opens your Excel file.
             Workbook workbook = new XSSFWorkbook(fis)) {             //Uses XSSFWorkbook because it’s a .xlsx file (modern Excel).

            Sheet sheet = workbook.getSheet(sheetName);   //looking for the specific in workbook
            if (sheet == null) {
                throw new RuntimeException("Sheet " + sheetName + " not found in " + filePath);   //if sheet is not available , it throws error
            }

            Row header = sheet.getRow(0);
            if (header == null) {
                throw new RuntimeException("Header row missing in sheet " + sheetName);
            }
            int columns = header.getLastCellNum();
            int rows = sheet.getLastRowNum();

            for (int r = 1; r <= rows; r++) {
                Row row = sheet.getRow(r);
                if (row == null) continue;
                Map<String, String> rowMap = new HashMap<>();
                for (int c = 0; c < columns; c++) {
                    Cell hCell = header.getCell(c, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                    String key = hCell.getStringCellValue();
                    Cell cell = row.getCell(c, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                    rowMap.put(key, getCellText(cell));
                }
                dataList.add(rowMap);
            }

        } catch (IOException e) {
            throw new RuntimeException("Failed to read Excel file: " + e.getMessage(), e);
        }
        return dataList;
    }

    private static String getCellText(Cell cell) {
        if (cell == null)
            return "";

        if (cell.getCellType() == CellType.NUMERIC) {
            if (DateUtil.isCellDateFormatted(cell)) {
                return cell.getDateCellValue().toString();
            } else {
                double num = cell.getNumericCellValue();
                return (num == (long) num) ? String.valueOf((long) num) : String.valueOf(num);
            }
        } else if (cell.getCellType() == CellType.STRING) {
            return cell.getStringCellValue().trim();
        } else if (cell.getCellType() == CellType.BOOLEAN) {
            return String.valueOf(cell.getBooleanCellValue());
        } else {
            return "";
        }
    }
}


