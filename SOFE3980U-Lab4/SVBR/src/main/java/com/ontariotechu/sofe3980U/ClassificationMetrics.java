package com.ontariotechu.sofe3980U;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ClassificationMetrics {

    /**
     * Binary cross entropy (log loss) for label and predicted probability.
     */
    public static float binaryCrossEntropy(int[] yTrue, float[] yPred) {
        double sum = 0.0;
        for (int i = 0; i < yTrue.length; i++) {
            float p = clip(yPred[i]);
            if (yTrue[i] == 1) {
                sum += -Math.log(p);
            } else {
                sum += -Math.log(1 - p);
            }
        }
        return (float) (sum / yTrue.length);
    }

    private static float clip(float p) {
        // Avoid log(0)
        if (p <= 0f) return Float.MIN_VALUE;
        if (p >= 1f) return 1f - Float.MIN_VALUE;
        return p;
    }

    public record ConfusionMatrix(int tp, int fp, int fn, int tn) {}

    public static ConfusionMatrix confusionMatrix(int[] yTrue, float[] yPred, float threshold) {
        int tp = 0;
        int fp = 0;
        int fn = 0;
        int tn = 0;
        for (int i = 0; i < yTrue.length; i++) {
            int actual = yTrue[i];
            int predicted = (yPred[i] >= threshold) ? 1 : 0;
            if (predicted == 1) {
                if (actual == 1) {
                    tp++;
                } else {
                    fp++;
                }
            } else {
                if (actual == 1) {
                    fn++;
                } else {
                    tn++;
                }
            }
        }
        return new ConfusionMatrix(tp, fp, fn, tn);
    }

    public static float accuracy(ConfusionMatrix cm) {
        float total = cm.tp() + cm.fp() + cm.fn() + cm.tn();
        if (total == 0) return 0f;
        return (cm.tp() + cm.tn()) / total;
    }

    public static float precision(ConfusionMatrix cm) {
        float denom = cm.tp() + cm.fp();
        if (denom == 0) return 0f;
        return cm.tp() / denom;
    }

    public static float recall(ConfusionMatrix cm) {
        float denom = cm.tp() + cm.fn();
        if (denom == 0) return 0f;
        return cm.tp() / denom;
    }

    public static float f1Score(float precision, float recall) {
        if (precision + recall == 0f) return 0f;
        return 2 * precision * recall / (precision + recall);
    }

    public static float aucRoc(int[] yTrue, float[] yPred) {
        // Compute AUC using the trapezoidal rule on the ROC curve.
        int n = yTrue.length;
        // Pair scores with labels and sort descending by score.
        List<ScoreLabel> list = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            list.add(new ScoreLabel(yPred[i], yTrue[i]));
        }
        list.sort(Comparator.comparingDouble(ScoreLabel::score).reversed());

        int positives = 0;
        int negatives = 0;
        for (int label : yTrue) {
            if (label == 1) positives++;
            else negatives++;
        }
        if (positives == 0 || negatives == 0) {
            return 0f;
        }

        double tp = 0;
        double fp = 0;
        double prevFpr = 0;
        double prevTpr = 0;
        double auc = 0;

        for (ScoreLabel sl : list) {
            if (sl.label == 1) {
                tp++;
            } else {
                fp++;
            }
            double tpr = tp / positives;
            double fpr = fp / negatives;
            // Trapezoid area between previous point and this point
            auc += (fpr - prevFpr) * (tpr + prevTpr) / 2.0;
            prevTpr = tpr;
            prevFpr = fpr;
        }

        return (float) auc;
    }

    private record ScoreLabel(float score, int label) {}
}
