package org.solid;

public class ProcessDocument {
    void processAndSave(Document document,String additional){
        document.open();
        String existingDocument = document.getData();
        System.out.println("document Opened successfully");
        document.save(existingDocument+" new document added "+ additional);
        System.out.println("Document processed successful");
    }

    public static void main(String[] args) {
        Document regularDoc = new Document("Initial project proposal content.");
        ReadOnlyDocument confidentialReport = new ReadOnlyDocument("Top secret government data.");

        ProcessDocument processor = new ProcessDocument();

        System.out.println("--- Processing Regular Document ---");
        processor.processAndSave(regularDoc, "Reviewed");

        System.out.println("\n--- Processing ReadOnly Document ---");
        try {
            processor.processAndSave(confidentialReport, "Reviewed by Bob");
        } catch (UnsupportedOperationException e) {
            System.err.println("Error: " + e.getMessage());
        }

    }
}
