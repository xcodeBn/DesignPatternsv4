package com.designpatterns.behavioral.templatemethod;

/**
 * Demo class demonstrating the Template Method Design Pattern.
 * Shows how the same algorithm structure can be used with different implementations.
 * <p>
 * The Template Method pattern defines the skeleton of an algorithm in a base class,
 * but lets subclasses override specific steps of the algorithm without changing its structure.
 *
 * @author Hassan Bazzoun
 */
public class TemplateMethodDemo {

    public static void main(String[] args) {
        System.out.println("==========================================================");
        System.out.println("       TEMPLATE METHOD PATTERN - DATA PROCESSING DEMO");
        System.out.println("==========================================================");
        System.out.println("\nThe Template Method pattern defines the skeleton of an");
        System.out.println("algorithm in a base class, but lets subclasses override");
        System.out.println("specific steps without changing the algorithm's structure.");
        System.out.println("\nIn this demo, we'll process data in three different formats:");
        System.out.println("1. CSV (Comma-Separated Values)");
        System.out.println("2. JSON (JavaScript Object Notation)");
        System.out.println("3. XML (eXtensible Markup Language)");
        System.out.println("\nAll processors follow the same algorithm:");
        System.out.println("  Read -> Parse -> Validate -> Transform -> Generate Output");
        System.out.println("==========================================================\n");

        // Scenario 1: Process CSV data
        System.out.println("\n##########################################################");
        System.out.println("SCENARIO 1: Processing CSV Data");
        System.out.println("##########################################################");

        DataProcessor csvProcessor = new CSVDataProcessor();
        String csvOutput = csvProcessor.processData("products.csv");

        System.out.println("Final CSV Output:");
        System.out.println("--------------------------------------------------");
        System.out.println(csvOutput);
        System.out.println("--------------------------------------------------");

        // Scenario 2: Process JSON data (with transformation)
        System.out.println("\n##########################################################");
        System.out.println("SCENARIO 2: Processing JSON Data");
        System.out.println("##########################################################");
        System.out.println("Note: JSON processor includes data transformation step");

        DataProcessor jsonProcessor = new JSONDataProcessor();
        String jsonOutput = jsonProcessor.processData("inventory.json");

        System.out.println("Final JSON Output:");
        System.out.println("--------------------------------------------------");
        System.out.println(jsonOutput);
        System.out.println("--------------------------------------------------");

        // Scenario 3: Process XML data (with transformation)
        System.out.println("\n##########################################################");
        System.out.println("SCENARIO 3: Processing XML Data");
        System.out.println("##########################################################");
        System.out.println("Note: XML processor includes data transformation step");

        DataProcessor xmlProcessor = new XMLDataProcessor();
        String xmlOutput = xmlProcessor.processData("catalog.xml");

        System.out.println("Final XML Output:");
        System.out.println("--------------------------------------------------");
        System.out.println(xmlOutput);
        System.out.println("--------------------------------------------------");

        // Scenario 4: Demonstrate polymorphism
        System.out.println("\n##########################################################");
        System.out.println("SCENARIO 4: Polymorphism - Switching Processors at Runtime");
        System.out.println("##########################################################");

        // Array of different processors
        DataProcessor[] processors = {
            new CSVDataProcessor(),
            new JSONDataProcessor(),
            new XMLDataProcessor()
        };

        System.out.println("\nProcessing the same logical data with different formats:\n");

        for (DataProcessor processor : processors) {
            System.out.println(">>> Using " + processor.getClass().getSimpleName());
            String output = processor.processData("data_source");
            System.out.println("Output preview: " + output.substring(0, Math.min(100, output.length())) + "...\n");
        }

        // Scenario 5: Custom processor demonstration
        System.out.println("\n##########################################################");
        System.out.println("SCENARIO 5: Extensibility - Custom Processor");
        System.out.println("##########################################################");
        System.out.println("The Template Method pattern makes it easy to add new");
        System.out.println("data formats by simply extending the base class.\n");

        // Create a custom processor
        DataProcessor customProcessor = new DataProcessor() {
            @Override
            protected String readData(String source) {
                System.out.println("Reading CUSTOM format data from: " + source);
                return "A:100|B:200|C:300";
            }

            @Override
            protected java.util.List<DataRecord> parseData(String rawData) {
                System.out.println("Parsing CUSTOM format data...");
                java.util.List<DataRecord> records = new java.util.ArrayList<>();
                String[] pairs = rawData.split("\\|");
                for (String pair : pairs) {
                    String[] parts = pair.split(":");
                    if (parts.length == 2) {
                        DataRecord record = new DataRecord(
                            String.valueOf(records.size() + 1),
                            parts[0],
                            parts[1]
                        );
                        records.add(record);
                        System.out.println("  Parsed: " + record);
                    }
                }
                return records;
            }

            @Override
            protected String generateOutput(java.util.List<DataRecord> records) {
                System.out.println("Generating CUSTOM format output...");
                StringBuilder output = new StringBuilder();
                for (DataRecord record : records) {
                    output.append(record.getName())
                          .append(":")
                          .append(record.getValue())
                          .append("|");
                }
                return output.toString();
            }

            @Override
            protected String getProcessorType() {
                return "CUSTOM";
            }
        };

        String customOutput = customProcessor.processData("custom_data.txt");
        System.out.println("Final CUSTOM Output:");
        System.out.println("--------------------------------------------------");
        System.out.println(customOutput);
        System.out.println("--------------------------------------------------");

        // Summary
        System.out.println("\n==========================================================");
        System.out.println("       TEMPLATE METHOD PATTERN DEMO COMPLETE");
        System.out.println("==========================================================");
        System.out.println("\nKey Takeaways:");
        System.out.println("1. Template Method defines algorithm skeleton in base class");
        System.out.println("2. Subclasses implement specific steps without changing structure");
        System.out.println("3. Promotes code reuse and consistency across implementations");
        System.out.println("4. Hook methods provide optional customization points");
        System.out.println("5. New processors can be added without modifying existing code");
        System.out.println("\nReal-world Applications:");
        System.out.println("• Data import/export in different formats");
        System.out.println("• Testing frameworks (setup, test, teardown)");
        System.out.println("• Document generation (PDF, Word, HTML)");
        System.out.println("• Build processes (compile, test, package, deploy)");
        System.out.println("• Game AI (perceive, think, act)");
        System.out.println("==========================================================\n");
    }
}
