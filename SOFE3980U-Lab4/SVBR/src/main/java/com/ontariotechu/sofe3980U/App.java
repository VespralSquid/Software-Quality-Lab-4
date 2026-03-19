package com.ontariotechu.sofe3980U;

import java.io.FileReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;

/**
 * Evaluate binary classification models.
 */
public class App {

    public static void main(String[] args) {
        String[] filePaths = {"model_1.csv", "model_2.csv", "model_3.csv"};

        List<ClassificationReport> reports = new ArrayList<>();
        for (String path : filePaths) {
            try (FileReader filereader = new FileReader(path);
                 CSVReader csvReader = new CSVReaderBuilder(filereader).withSkipLines(1).build()) {

                List<String[]> allData = csvReader.readAll();
                int n = allData.size();
                int[] yTrue = new int[n];
                float[] yPred = new float[n];

                for (int i = 0; i < n; i++) {
                    String[] row = allData.get(i);
                    yTrue[i] = Integer.parseInt(row[0]);
                    yPred[i] = Float.parseFloat(row[1]);
                }

                ClassificationReport report = ClassificationReport.from(path, yTrue, yPred);
                reports.add(report);
                printReport(report);
            } catch (Exception e) {
                System.out.println("Error reading the CSV file: " + path);
                return;
            }
        }

        printBestModels(reports);
    }

    private static void printReport(ClassificationReport r) {
        System.out.println("for " + r.modelName());
        System.out.printf("\tBCE =%.7f%n", r.bce());
        System.out.println("\tConfusion matrix");
        System.out.println("\t\t\t\ty=1      y=0");
        System.out.printf("\t\t y^=1    %d    %d%n", r.tp(), r.fp());
        System.out.printf("\t\t y^=0    %d     %d%n", r.fn(), r.tn());
        System.out.printf("\tAccuracy =%.4f%n", r.accuracy());
        System.out.printf("\tPrecision =%.7f%n", r.precision());
        System.out.printf("\tRecall =%.8f%n", r.recall());
        System.out.printf("\tf1 score =%.8f%n", r.f1());
        System.out.printf("\tauc roc =%.8f%n", r.aucRoc());
    }

    private static void printBestModels(List<ClassificationReport> reports) {
        ClassificationReport bestBce = reports.stream().min(Comparator.comparing(ClassificationReport::bce)).orElse(null);
        ClassificationReport bestAcc = reports.stream().max(Comparator.comparing(ClassificationReport::accuracy)).orElse(null);
        ClassificationReport bestPrec = reports.stream().max(Comparator.comparing(ClassificationReport::precision)).orElse(null);
        ClassificationReport bestRec = reports.stream().max(Comparator.comparing(ClassificationReport::recall)).orElse(null);
        ClassificationReport bestF1 = reports.stream().max(Comparator.comparing(ClassificationReport::f1)).orElse(null);
        ClassificationReport bestAuc = reports.stream().max(Comparator.comparing(ClassificationReport::aucRoc)).orElse(null);

        if (bestBce != null) System.out.println("According to BCE, The best model is " + bestBce.modelName());
        if (bestAcc != null) System.out.println("According to Accuracy, The best model is " + bestAcc.modelName());
        if (bestPrec != null) System.out.println("According to Precision, The best model is " + bestPrec.modelName());
        if (bestRec != null) System.out.println("According to Recall, The best model is " + bestRec.modelName());
        if (bestF1 != null) System.out.println("According to F1 score, The best model is " + bestF1.modelName());
        if (bestAuc != null) System.out.println("According to AUC ROC, The best model is " + bestAuc.modelName());
    }
}
