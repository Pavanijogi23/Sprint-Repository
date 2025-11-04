package com.Utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {

    File file;
    FileInputStream fis;
    XSSFWorkbook workbook;
    XSSFSheet sheet;

    public ExcelReader(String path) {
        try {
            file = new File(path);
            fis = new FileInputStream(file);
            workbook = new XSSFWorkbook(fis);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String getcelldata(int sheetno, int row, int col) {
    	sheet = workbook.getSheetAt(sheetno);
        Cell cell = sheet.getRow(row).getCell(col);
        DataFormatter formatter = new DataFormatter();
        return formatter.formatCellValue(cell); // Handles all cell types
    }

    public int getrowcount(int sheetno) {
        sheet = workbook.getSheetAt(sheetno);
        return sheet.getLastRowNum();
    }

    public int getcolcount(int sheetno) {
        sheet = workbook.getSheetAt(sheetno);
        return sheet.getRow(0).getLastCellNum();
    }
}