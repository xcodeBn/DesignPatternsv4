package com.designpatterns.behavioral.templatemethod;

import java.util.ArrayList;
import java.util.List;

/**
 * Concrete implementation of DataProcessor for CSV format.
 * This class implements the abstract methods to handle CSV-specific data processing.
 *
 * CSV Format: Comma-Separated Values
 * Example: id,name,value
 *
 * @author Hassan Bazzoun
 */
public class CSVDataProcessor extends DataProcessor {

    /**
     * Read CSV data from the source.
     * In a real application, this might read from a file or database.
     *
     * @param source the source identifier for the CSV data
     * @return the raw CSV data as a String
     */
    @Override
    protected String readData(String source) {
        System.out.println("Reading CSV data from: " + source);
        // Simulate reading CSV data
        // In real application, this would read from a file
        return """
                id,name,value
                1,Product A,100.50
                2,Product B,250.75
                3,Product C,89.99
                """;
    }

    /**
     * Parse CSV data into DataRecord objects.
     * Splits by lines, then splits each line by commas.
     *
     * @param rawData the raw CSV data
     * @return a list of parsed DataRecord objects
     */
    @Override
    protected List<DataRecord> parseData(String rawData) {
        System.out.println("Parsing CSV data...");
        List<DataRecord> records = new ArrayList<>();

        String[] lines = rawData.trim().split("\n");

        // Skip header row (index 0), start from index 1
        for (int i = 1; i < lines.length; i++) {
            String line = lines[i].trim();
            if (!line.isEmpty()) {
                String[] fields = line.split(",");
                if (fields.length >= 3) {
                    DataRecord record = new DataRecord(
                        fields[0].trim(),
                        fields[1].trim(),
                        fields[2].trim()
                    );
                    records.add(record);
                    System.out.println("  Parsed: " + record);
                }
            }
        }

        return records;
    }

    /**
     * Validate CSV data records.
     * Checks that all required fields are present and values are numeric.
     *
     * @param records the records to validate
     * @return true if all records are valid, false otherwise
     */
    @Override
    protected boolean validateData(List<DataRecord> records) {
        // First, call parent validation
        if (!super.validateData(records)) {
            return false;
        }

        System.out.println("Validating CSV data...");

        // CSV-specific validation: check that values are numeric
        for (DataRecord record : records) {
            try {
                Double.parseDouble(record.getValue());
            } catch (NumberFormatException e) {
                System.out.println("  Invalid numeric value: " + record.getValue());
                return false;
            }
        }

        System.out.println("  All values are valid numbers");
        return true;
    }

    /**
     * Generate CSV output from the processed data.
     *
     * @param records the processed data records
     * @return the CSV formatted output
     */
    @Override
    protected String generateOutput(List<DataRecord> records) {
        System.out.println("Generating CSV output...");
        StringBuilder output = new StringBuilder();

        // Add header
        output.append("id,name,value\n");

        // Add data rows
        for (DataRecord record : records) {
            output.append(record.getId()).append(",")
                  .append(record.getName()).append(",")
                  .append(record.getValue()).append("\n");
        }

        return output.toString();
    }

    /**
     * Get the processor type name.
     *
     * @return "CSV"
     */
    @Override
    protected String getProcessorType() {
        return "CSV";
    }
}
