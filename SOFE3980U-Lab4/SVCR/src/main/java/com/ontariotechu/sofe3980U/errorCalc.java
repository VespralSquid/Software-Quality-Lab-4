package com.ontariotechu.sofe3980U;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class errorCalc {
    private static float calculateMAE(float[] y_true, float[] y_predicted) {
        float sum = 0;
        for (int i = 0; i < y_true.length; i++) {
            sum += Math.abs(y_true[i] - y_predicted[i]);
        }
        return sum / y_true.length;
    }

    private static float calculateMSE(float[] y_true, float[] y_predicted) {
        float sum = 0;
        for (int i = 0; i < y_true.length; i++) {
            sum += Math.pow(y_true[i] - y_predicted[i], 2);
        }
        return sum / y_true.length;
    }

    private static float calculateMARE(float[] y_true, float[] y_predicted) {
        float sum = 0;
        for (int i = 0; i < y_true.length; i++) {
            sum += Math.abs(y_true[i] - y_predicted[i]) / Math.abs(y_true[i]);
        }
        return sum / y_true.length;
    }
    //getting errors in an array where index 0 is MSE, index 1 is MAE and index 2 is MARE
    public static float[] getErrors(float[] y_true, float[] y_predicted){
        float[] errors = new float[3];
        errors[0] = calculateMSE(y_true, y_predicted); //MSE
        errors[1] = calculateMAE(y_true, y_predicted); //MAE
        errors[2] = calculateMARE(y_true, y_predicted);//MARE
        return errors;
    }

    public static void printErrors(float[] y_true, float[] y_predicted) {
        float[] errors = getErrors(y_true, y_predicted);
        System.out.println("MSE: " + errors[0]);
        System.out.println("MAE: " + errors[1]);
        System.out.println("MARE: " + errors[2]);
    }

    // Return best model in terms of each error type
    public static String CompareModels(List<ModelResult> results) {
        ModelResult bestMse = Collections.min(results, Comparator.comparing(ModelResult::mse));
        ModelResult bestMae = Collections.min(results, Comparator.comparing(ModelResult::mae));
        ModelResult bestMare = Collections.min(results, Comparator.comparing(ModelResult::mare));

        return "According to MSE, the best model is " + bestMse.name() +
               "\nAccording to MAE, the best model is " + bestMae.name() +
               "\nAccording to MARE, the best model is " + bestMare.name();
    }
}


