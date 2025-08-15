import weka.core.Instances;
import weka.core.converters.ConverterUtils.DataSource;
import weka.filters.Filter;
import weka.filters.unsupervised.attribute.StringToWordVector;
import weka.classifiers.Classifier;
import weka.classifiers.bayes.NaiveBayes;
import weka.classifiers.Evaluation; // New import
import java.util.Random; // New import

public class SpamFilter {

    public static void main(String[] args) {
        try {
            // Steps 1, 2 & 3 (from before)
            DataSource source = new DataSource("data/spam.arff");
            Instances dataset = source.getDataSet();
            dataset.setClassIndex(dataset.numAttributes() - 1);

            StringToWordVector filter = new StringToWordVector();
            filter.setInputFormat(dataset);
            Instances filteredData = Filter.useFilter(dataset, filter);

            Classifier model = new NaiveBayes();
            model.buildClassifier(filteredData);
            
            // Step 4: Evaluate the model
            System.out.println("\n=== Evaluating Model ===");
            Evaluation eval = new Evaluation(filteredData);
            eval.crossValidateModel(model, filteredData, 10, new Random(1)); // 10-fold cross-validation

            // Step 5: Print the results
            System.out.println(eval.toSummaryString("\nResults\n======\n", false));


        } catch (Exception e) {
            System.err.println("Error during Weka processing.");
            e.printStackTrace();
        }
    }
}