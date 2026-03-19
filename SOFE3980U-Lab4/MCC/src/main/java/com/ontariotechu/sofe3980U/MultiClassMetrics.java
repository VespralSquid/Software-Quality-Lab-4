package com.ontariotechu.sofe3980U;

public class MultiClassMetrics {

    /**
     * Multiclass cross entropy (negative log likelihood) using natural log.
     * Assumes true labels are in {1..numClasses} and predictions are probabilities.
     */
    public static float crossEntropy(int[] yTrue, float[][] yPred) {
        double sum = 0.0;
        int n = yTrue.length;
        for (int i = 0; i < n; i++) {
            int label = yTrue[i];
            float p = clip(yPred[i][label - 1]);
            sum += -Math.log(p);
        }
        return (float) (sum / n);
    }

    private static float clip(float p) {
        if (p <= 0f) return Float.MIN_VALUE;
        if (p >= 1f) return 1f - Float.MIN_VALUE;
        return p;
    }

    /**
     * Builds a confusion matrix where rows are predicted labels and columns are true labels.
     * Labels are assumed to be in {1..numClasses}.
     */
    public static int[][] confusionMatrix(int[] yTrue, float[][] yPred, int numClasses) {
        int[][] cm = new int[numClasses][numClasses];
        int n = yTrue.length;
        for (int i = 0; i < n; i++) {
            int actual = yTrue[i];
            int predicted = argmax(yPred[i]) + 1; // 1-based label
            cm[predicted - 1][actual - 1]++;
        }
        return cm;
    }

    private static int argmax(float[] arr) {
        int best = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > arr[best]) {
                best = i;
            }
        }
        return best;
    }
}
