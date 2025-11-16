package com.designpatterns.behavioral.templatemethod;

import java.util.ArrayList;
import java.util.List;

/**
 * Concrete implementation of DataProcessor for XML format.
 * This class implements the abstract methods to handle XML-specific data processing.
 *
 * XML Format: eXtensible Markup Language
 * Example: <record><id>1</id><name>Product A</name><value>100.50</value></record>
 *
 * @author Hassan Bazzoun
 */
public class XMLDataProcessor extends DataProcessor {

    /**
     * Read XML data from the source.
     * In a real application, this might read from a file or web service.
     *
     * @param source the source identifier for the XML data
     * @return the raw XML data as a String
     */
    @Override
    protected String readData(String source) {
        System.out.println("Reading XML data from: " + source);
        // Simulate reading XML data
        // In real application, this would read from a file or web service
        return """
                <?xml version="1.0" encoding="UTF-8"?>
                <records>
                    <record>
                        <id>501</id>
                        <name>Server</name>
                        <value>2499.99</value>
                    </record>
                    <record>
                        <id>502</id>
                        <name>Monitor</name>
                        <value>399.99</value>
                    </record>
                    <record>
                        <id>503</id>
                        <name>Printer</name>
                        <value>299.99</value>
                    </record>
                </records>
                """;
    }

    /**
     * Parse XML data into DataRecord objects.
     * Simple parsing logic - in production, you'd use a proper XML parser like DOM or SAX.
     *
     * @param rawData the raw XML data
     * @return a list of parsed DataRecord objects
     */
    @Override
    protected List<DataRecord> parseData(String rawData) {
        System.out.println("Parsing XML data...");
        List<DataRecord> records = new ArrayList<>();

        // Simple XML parsing (in real app, use proper XML parser)
        String[] recordStrings = rawData.split("<record>");

        for (String recordStr : recordStrings) {
            if (!recordStr.contains("</record>")) {
                continue;
            }

            String id = extractXmlValue(recordStr, "id");
            String name = extractXmlValue(recordStr, "name");
            String value = extractXmlValue(recordStr, "value");

            if (id != null && name != null && value != null) {
                DataRecord record = new DataRecord(id, name, value);
                records.add(record);
                System.out.println("  Parsed: " + record);
            }
        }

        return records;
    }

    /**
     * Helper method to extract a value from an XML-like string.
     *
     * @param xml the XML string
     * @param tag the tag name to extract
     * @return the extracted value, or null if not found
     */
    private String extractXmlValue(String xml, String tag) {
        String startTag = "<" + tag + ">";
        String endTag = "</" + tag + ">";

        int startIndex = xml.indexOf(startTag);
        if (startIndex == -1) {
            return null;
        }

        startIndex += startTag.length();
        int endIndex = xml.indexOf(endTag, startIndex);

        if (endIndex == -1) {
            return null;
        }

        return xml.substring(startIndex, endIndex).trim();
    }

    /**
     * Validate XML data records.
     * Checks that all fields are non-empty and IDs are numeric.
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

        System.out.println("Validating XML data...");

        // XML-specific validation
        for (DataRecord record : records) {
            // Check that all fields are non-empty
            if (record.getId().isEmpty() || record.getName().isEmpty() || record.getValue().isEmpty()) {
                System.out.println("  Empty field found in record: " + record);
                return false;
            }

            // Check if ID is numeric
            try {
                Integer.parseInt(record.getId());
            } catch (NumberFormatException e) {
                System.out.println("  Invalid ID (not numeric): " + record.getId());
                return false;
            }

            // Check if value is numeric
            try {
                Double.parseDouble(record.getValue());
            } catch (NumberFormatException e) {
                System.out.println("  Invalid value (not numeric): " + record.getValue());
                return false;
            }
        }

        System.out.println("  All fields are valid and properly formatted");
        return true;
    }

    /**
     * Generate XML output from the processed data.
     *
     * @param records the processed data records
     * @return the XML formatted output
     */
    @Override
    protected String generateOutput(List<DataRecord> records) {
        System.out.println("Generating XML output...");
        StringBuilder output = new StringBuilder();

        output.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        output.append("<records>\n");

        for (DataRecord record : records) {
            output.append("  <record>\n");
            output.append("    <id>").append(record.getId()).append("</id>\n");
            output.append("    <name>").append(record.getName()).append("</name>\n");
            output.append("    <value>").append(record.getValue()).append("</value>\n");
            output.append("  </record>\n");
        }

        output.append("</records>");

        return output.toString();
    }

    /**
     * Get the processor type name.
     *
     * @return "XML"
     */
    @Override
    protected String getProcessorType() {
        return "XML";
    }

    /**
     * Enable transformation for XML processing.
     * Demonstrates another use of the hook method.
     *
     * @return true to enable transformation
     */
    @Override
    protected boolean requiresTransformation() {
        return true;
    }

    /**
     * Transform the data by adding a prefix to IDs.
     * This demonstrates how different subclasses can implement
     * different transformations.
     *
     * @param records the records to transform
     */
    @Override
    protected void transformData(List<DataRecord> records) {
        System.out.println("Transforming XML data...");
        System.out.println("  Adding 'XML-' prefix to all IDs");

        for (DataRecord record : records) {
            String originalId = record.getId();
            String transformedId = "XML-" + originalId;
            record.setId(transformedId);
            System.out.println("  " + originalId + " -> " + transformedId);
        }
    }
}
