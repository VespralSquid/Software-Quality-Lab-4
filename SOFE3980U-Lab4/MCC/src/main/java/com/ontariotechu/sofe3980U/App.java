package com.ontariotechu.sofe3980U;

import java.io.FileReader;
import java.util.List;

import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;

/**
 * Evaluate multiclass classification (5 classes) using model.csv.
 */
public class App {

    public static void main(String[] args) {
        String filePath = "model.csv";

        List<String[]> allData;
        try (FileReader filereader = new FileReader(filePath);
             CSVReader csvReader = new CSVReaderBuilder(filereader).withSkipLines(1).build()) {
            allData = csvReader.readAll();
        } catch (Exception e) {
            System.out.println("Error reading the CSV file");
            return;
        }

        int n = allData.size();
        int[] yTrue = new int[n];
        float[][] yPred = new float[n][5];

        for (int i = 0; i < n; i++) {
            String[] row = allData.get(i);
            yTrue[i] = Integer.parseInt(row[0]);
            for (int j = 0; j < 5; j++) {
                yPred[i][j] = Float.parseFloat(row[j + 1]);
            }
        }

        MultiClassReport report = MultiClassReport.from(filePath, yTrue, yPred);
        printReport(report);
    }

    private static void printReport(MultiClassReport report) {
        System.out.printf("CE =%.7f%n", report.crossEntropy());
        System.out.println("Confusion matrix");
        System.out.println("\t\t\ty=1      y=2     y=3     y=4     y=5");

        int[][] cm = report.confusionMatrix();
        for (int r = 0; r < cm.length; r++) {
            System.out.printf("\t\ty^=%d", r + 1);
            for (int c = 0; c < cm[r].length; c++) {
                System.out.printf("    %d", cm[r][c]);
            }
            System.out.println();
        }
    }
}
