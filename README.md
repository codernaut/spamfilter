# SpamFilter Java Example

This project is a simple Java example for learning text classification and feature extraction using the Weka machine learning library. It demonstrates how to load a dataset, extract features from text, train a NaiveBayes classifier, and evaluate the model's performance.

## Features
- Loads a text dataset in ARFF format
- Converts text to feature vectors using `StringToWordVector`
- Trains a NaiveBayes classifier
- Evaluates the model using 10-fold cross-validation

## Requirements
- Java 8 or higher
- Maven

## Setup
1. Clone this repository:
   ```sh
   git clone <your-repo-url>
   cd spamfilter
   ```
2. Make sure you have Java and Maven installed:
   ```sh
   java -version
   mvn -version
   ```
3. The ARFF dataset is located at `data/spam.arff`. You can edit or expand it as needed.

## Build
To build the project, run:
```sh
mvn clean package
```

## Run
To run the program:
```sh
mvn exec:java -Dexec.mainClass=SpamFilter
```

Or, if you want to run the compiled class directly:
```sh
java -cp target/spamfilter-1.0-SNAPSHOT.jar;target/dependency/* SpamFilter
```

## About
This project is for educational purposes, demonstrating basic text classification and feature extraction in Java using Weka.

---

Feel free to fork, modify, and use for your own learning!
