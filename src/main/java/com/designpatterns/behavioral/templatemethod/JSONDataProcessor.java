package com.designpatterns.behavioral.templatemethod;

import java.util.ArrayList;
import java.util.List;

/**
 * Concrete implementation of DataProcessor for JSON format.
 * This class implements the abstract methods to handle JSON-specific data processing.
 * Demonstrates the use of the transformation hook method.
 *
 * JSON Format: JavaScript Object Notation
 * Example: {"id": "1", "name": "Product A", "value": "100.50"}
 *
 * @author Hassan Bazzoun
 */
public class JSONDataProcessor extends DataProcessor {

    /**
     * Read JSON data from the source.
     * In a real application, this might read from a file or API.
     *
     * @param source the source identifier for the JSON data
     * @return the raw JSON data as a String
     */
    @Override
    protected String readData(String source) {
        System.out.println("Reading JSON data from: " + source);
        // Simulate reading JSON data
        // In real application, this would read from a file or API
        return """
                [
                  {"id": "101", "name": "Laptop", "value": "999.99"},
                  {"id": "102", "name": "Mouse", "value": "29.99"},
                  {"id": "103", "name": "Keyboard", "value": "79.99"}
                ]
                """;
    }

    /**
     * Parse JSON data into DataRecord objects.
     * Simple parsing logic - in production, you'd use a JSON library like Jackson or Gson.
     *
     * @param rawData the raw JSON data
     * @return a list of parsed DataRecord objects
     */
    @Override
    protected List<DataRecord> parseData(String rawData) {
        System.out.println("Parsing JSON data...");
        List<DataRecord> records = new ArrayList<>();

        // Simple JSON parsing (in real app, use Jackson/Gson)
        String[] objects = rawData.split("\\},");

        for (String obj : objects) {
            // Extract values using simple string manipulation
            String id = extractValue(obj, "id");
            String name = extractValue(obj, "name");
            String value = extractValue(obj, "value");

            if (id != null && name != null && value != null) {
                DataRecord record = new DataRecord(id, name, value);
                records.add(record);
                System.out.println("  Parsed: " + record);
            }
        }

        return records;
    }

    /**
     * Helper method to extract a value from a JSON-like string.
     *
     * @param json the JSON string
     * @param key the key to extract
     * @return the extracted value, or null if not found
     */
    private String extractValue(String json, String key) {
        String searchKey = "\"" + key + "\"";
        int startIndex = json.indexOf(searchKey);
        if (startIndex == -1) {
            return null;
        }

        startIndex = json.indexOf(":", startIndex) + 1;
        int endIndex = json.indexOf(",", startIndex);
        if (endIndex == -1) {
            endIndex = json.indexOf("}", startIndex);
        }

        // Safety check: if still not found, use end of string
        if (endIndex == -1) {
            endIndex = json.length();
        }

        String value = json.substring(startIndex, endIndex).trim();
        // Remove quotes
        return value.replace("\"", "").trim();
    }

    /**
     * Enable transformation for JSON processing.
     * This demonstrates the hook method pattern.
     *
     * @return true to enable transformation
     */
    @Override
    protected boolean requiresTransformation() {
        return true;
    }

    /**
     * Transform the data by converting values to uppercase names.
     * This demonstrates how subclasses can add custom processing steps.
     *
     * @param records the records to transform
     */
    @Override
    protected void transformData(List<DataRecord> records) {
        System.out.println("Transforming JSON data...");
        System.out.println("  Converting product names to uppercase");

        for (DataRecord record : records) {
            String originalName = record.getName();
            String transformedName = originalName.toUpperCase();
            record.setName(transformedName);
            System.out.println("  " + originalName + " -> " + transformedName);
        }
    }

    /**
     * Validate JSON data records.
     * Checks that IDs are numeric and values are numeric.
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

        System.out.println("Validating JSON data...");

        // JSON-specific validation
        for (DataRecord record : records) {
            // Check if ID is numeric
            try {
                Integer.parseInt(record.getId());
            } catch (NumberFormatException e) {
                System.out.println("  Invalid ID: " + record.getId());
                return false;
            }

            // Check if value is numeric
            try {
                Double.parseDouble(record.getValue());
            } catch (NumberFormatException e) {
                System.out.println("  Invalid value: " + record.getValue());
                return false;
            }
        }

        System.out.println("  All IDs and values are valid");
        return true;
    }

    /**
     * Generate JSON output from the processed data.
     *
     * @param records the processed data records
     * @return the JSON formatted output
     */
    @Override
    protected String generateOutput(List<DataRecord> records) {
        System.out.println("Generating JSON output...");
        StringBuilder output = new StringBuilder();

        output.append("[\n");

        for (int i = 0; i < records.size(); i++) {
            DataRecord record = records.get(i);
            output.append("  {\n");
            output.append("    \"id\": \"").append(record.getId()).append("\",\n");
            output.append("    \"name\": \"").append(record.getName()).append("\",\n");
            output.append("    \"value\": \"").append(record.getValue()).append("\"\n");
            output.append("  }");

            if (i < records.size() - 1) {
                output.append(",");
            }
            output.append("\n");
        }

        output.append("]");

        return output.toString();
    }

    /**
     * Get the processor type name.
     *
     * @return "JSON"
     */
    @Override
    protected String getProcessorType() {
        return "JSON";
    }
}
