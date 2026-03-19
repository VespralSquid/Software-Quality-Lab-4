package com.ontariotechu.sofe3980U;

public record MultiClassReport(String modelName, float crossEntropy, int[][] confusionMatrix) {

    public static MultiClassReport from(String modelName, int[] yTrue, float[][] yPred) {
        float ce = MultiClassMetrics.crossEntropy(yTrue, yPred);
        int[][] cm = MultiClassMetrics.confusionMatrix(yTrue, yPred, 5);
        return new MultiClassReport(modelName, ce, cm);
    }
}
