package com.designpatterns.behavioral.templatemethod;

import java.util.List;

/**
 * Abstract class defining the Template Method pattern for data processing.
 * This class defines the skeleton of the data processing algorithm, while
 * allowing subclasses to override specific steps without changing the algorithm's structure.
 *
 * The Template Method pattern is useful when you have an algorithm with a fixed sequence
 * of steps, but the implementation of individual steps may vary.
 *
 * @author Hassan Bazzoun
 */
public abstract class DataProcessor {

    /**
     * The Template Method - defines the skeleton of the data processing algorithm.
     * This method is final to prevent subclasses from changing the algorithm structure.
     *
     * The algorithm follows these steps:
     * 1. Read data from source
     * 2. Parse the data into a structured format
     * 3. Validate the parsed data
     * 4. Transform the data (if needed)
     * 5. Generate output
     *
     * @param source the source of the data to process
     * @return the processed data as a String
     */
    public final String processData(String source) {
        System.out.println("\n========================================");
        System.out.println("Starting " + getProcessorType() + " Data Processing");
        System.out.println("========================================\n");

        // Step 1: Read raw data
        String rawData = readData(source);
        System.out.println("✓ Data read successfully\n");

        // Step 2: Parse the data
        List<DataRecord> parsedData = parseData(rawData);
        System.out.println("✓ Data parsed successfully");
        System.out.println("  Records found: " + parsedData.size() + "\n");

        // Step 3: Validate the data
        if (!validateData(parsedData)) {
            System.out.println("✗ Data validation failed!");
            return "Error: Invalid data format";
        }
        System.out.println("✓ Data validated successfully\n");

        // Step 4: Transform the data (optional hook)
        if (requiresTransformation()) {
            transformData(parsedData);
            System.out.println("✓ Data transformed successfully\n");
        }

        // Step 5: Generate output
        String output = generateOutput(parsedData);
        System.out.println("✓ Output generated successfully\n");

        System.out.println("========================================");
        System.out.println(getProcessorType() + " Processing Complete");
        System.out.println("========================================\n");

        return output;
    }

    /**
     * Abstract method: Read data from the source.
     * Subclasses must implement this to read data in their specific format.
     *
     * @param source the source of the data
     * @return the raw data as a String
     */
    protected abstract String readData(String source);

    /**
     * Abstract method: Parse the raw data into structured records.
     * Subclasses must implement this to parse their specific data format.
     *
     * @param rawData the raw data to parse
     * @return a list of parsed DataRecord objects
     */
    protected abstract List<DataRecord> parseData(String rawData);

    /**
     * Abstract method: Generate output from the processed data.
     * Subclasses must implement this to generate output in their specific format.
     *
     * @param records the processed data records
     * @return the generated output as a String
     */
    protected abstract String generateOutput(List<DataRecord> records);

    /**
     * Abstract method: Get the type of processor.
     *
     * @return the processor type name
     */
    protected abstract String getProcessorType();

    /**
     * Hook method: Validate the parsed data.
     * Default implementation checks if data is not empty.
     * Subclasses can override this to add specific validation rules.
     *
     * @param records the records to validate
     * @return true if data is valid, false otherwise
     */
    protected boolean validateData(List<DataRecord> records) {
        return records != null && !records.isEmpty();
    }

    /**
     * Hook method: Determine if data transformation is required.
     * Default implementation returns false.
     * Subclasses can override this to enable transformation.
     *
     * @return true if transformation is required, false otherwise
     */
    protected boolean requiresTransformation() {
        return false;
    }

    /**
     * Hook method: Transform the data.
     * Default implementation does nothing.
     * Subclasses can override this to implement specific transformations.
     *
     * @param records the records to transform
     */
    protected void transformData(List<DataRecord> records) {
        // Default: no transformation
    }

    /**
     * Inner class representing a data record.
     * This is a simple data structure used by all processors.
     */
    public static class DataRecord {
        private String id;
        private String name;
        private String value;

        public DataRecord(String id, String name, String value) {
            this.id = id;
            this.name = name;
            this.value = value;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }

        @Override
        public String toString() {
            return "DataRecord{id='" + id + "', name='" + name + "', value='" + value + "'}";
        }
    }
}
