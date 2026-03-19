package com.ontariotechu.sofe3980U;

public record ClassificationReport(
        String modelName,
        float bce,
        int tp,
        int fp,
        int fn,
        int tn,
        float accuracy,
        float precision,
        float recall,
        float f1,
        float aucRoc
) {

    public static ClassificationReport from(String modelName, int[] yTrue, float[] yPred) {
        float bce = ClassificationMetrics.binaryCrossEntropy(yTrue, yPred);
        ClassificationMetrics.ConfusionMatrix cm = ClassificationMetrics.confusionMatrix(yTrue, yPred, 0.5f);
        float accuracy = ClassificationMetrics.accuracy(cm);
        float precision = ClassificationMetrics.precision(cm);
        float recall = ClassificationMetrics.recall(cm);
        float f1 = ClassificationMetrics.f1Score(precision, recall);
        float auc = ClassificationMetrics.aucRoc(yTrue, yPred);

        return new ClassificationReport(
                modelName,
                bce,
                cm.tp(),
                cm.fp(),
                cm.fn(),
                cm.tn(),
                accuracy,
                precision,
                recall,
                f1,
                auc
        );
    }
}
