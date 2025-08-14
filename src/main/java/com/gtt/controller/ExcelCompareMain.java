package com.gtt.controller;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.util.*;

public class ExcelCompareMain {

    public static void main(String[] args) {
        String file1Path = "C:\\Users\\Admin\\Desktop\\Alpharithm.xlsx";
        String file2Path = "C:\\Users\\Admin\\Desktop\\Alpha 2.xlsx";

        try {
            List<List<String>> sheet1Data = readExcel(file1Path);
            List<List<String>> sheet2Data = readExcel(file2Path);

            int mismatchCount = 0;

            System.out.println("Records from File 1 NOT found in File 2:");
            for (List<String> row1 : sheet1Data) {
                boolean found = false;
                for (List<String> row2 : sheet2Data) {
                    if (row1.equals(row2)) {
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    String empName = row1.size() > 1 ? row1.get(1) : ""; // NAME
                    String doj = row1.size() > 7 ? row1.get(7) : "";      // DOJ
                    System.out.println("Name: " + empName + ", DOJ: " + doj);
                    mismatchCount++;
                }
            }

            System.out.println("\nTotal employees with mismatched data: " + mismatchCount);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static List<List<String>> readExcel(String filePath) throws Exception {
        List<List<String>> data = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(new File(filePath));
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0);
            for (Row row : sheet) {
                List<String> rowData = new ArrayList<>();
                for (Cell cell : row) {
                    cell.setCellType(CellType.STRING);
                    rowData.add(cell.getStringCellValue().trim());
                }
                if (!rowData.isEmpty()) {
                    data.add(rowData);
                }
            }
        }
        return data;
    }
}
