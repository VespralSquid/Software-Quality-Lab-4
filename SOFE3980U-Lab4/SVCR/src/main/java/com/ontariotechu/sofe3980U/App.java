package com.ontariotechu.sofe3980U;


import java.io.FileReader; 
import java.util.List;
import com.opencsv.*;

/**
 * Evaluate Single Variable Continuous Regression
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        String[] filePath = {"model_1.csv", "model_2.csv", "model_3.csv"};
        List<String[]> allData;

        // Print first 10 rows of the first model for a quick sanity check
        try (FileReader filereader = new FileReader(filePath[0]);
             CSVReader csvReader = new CSVReaderBuilder(filereader).withSkipLines(1).build()) {
            allData = csvReader.readAll();
        } catch (Exception e) {
            System.out.println("Error reading the CSV file");
            return;
        }

        int count = 0;
        for (String[] row : allData) {
            float y_true = Float.parseFloat(row[0]);
            float y_predicted = Float.parseFloat(row[1]);
            System.out.print(y_true + "  \t  " + y_predicted);
            System.out.println();
            count++;
            if (count == 10) {
                break;
            }
        }

        // Calculate errors for each file and keep them for comparison
        List<ModelResult> results = new java.util.ArrayList<>();
        for (String path : filePath) {
            try (FileReader filereader = new FileReader(path);
                 CSVReader csvReader = new CSVReaderBuilder(filereader).withSkipLines(1).build()) {
                allData = csvReader.readAll();

                float[] y_true = new float[allData.size()];
                float[] y_predicted = new float[allData.size()];
                int i = 0;
                for (String[] row : allData) {
                    y_true[i] = Float.parseFloat(row[0]);
                    y_predicted[i] = Float.parseFloat(row[1]);
                    i++;
                }

                float[] errors = errorCalc.getErrors(y_true, y_predicted);
                results.add(new ModelResult(path, errors[0], errors[1], errors[2]));

                System.out.println("for " + path);
                errorCalc.printErrors(y_true, y_predicted);
            } catch (Exception e) {
                System.out.println("Error reading the CSV file");
                return;
            }
        }

        System.out.println(errorCalc.CompareModels(results));
    }
}
