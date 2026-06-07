package Week4;

import java.util.HashMap;
import java.util.Map;

public class HashMapImplementation {

    // Internal HashMap mapping student names (String) to Grades (Character/String)
    private final HashMap<String, String> gradeMap;

    // Constructor
    public HashMapImplementation() {
        this.gradeMap = new HashMap<>();
    }

    // 1. ADD / UPDATE: Places a key-value pair in the map
    public void addOrUpdateGrade(String studentName, String grade) {
        if (studentName == null || studentName.trim().isEmpty()) {
            System.out.println("Error: Student name cannot be null or empty.");
            return;
        }
        
        String key = studentName.trim();
        String cleanGrade = grade.trim().toUpperCase();

        // checking if the entry already exists to log the correct action
        if (gradeMap.containsKey(key)) {
            System.out.println("Updating record: \"" + key + "\" -> New Grade: " + cleanGrade);
        } else {
            System.out.println("Adding new record: \"" + key + "\" -> Grade: " + cleanGrade);
        }
        
        // put() handles both insertion and overwriting existing keys natively
        gradeMap.put(key, cleanGrade);
    }

    // 2. RETRIEVE: Fetches a grade based on the unique student name key
    public void retrieveGrade(String studentName) {
        if (studentName == null) return;
        String key = studentName.trim();

        System.out.println("Retrieving record for: \"" + key + "\"");
        if (gradeMap.containsKey(key)) {
            String grade = gradeMap.get(key);
            System.out.println(" -> Result Found: " + key + " earned an " + grade);
        } else {
            System.out.println(" -> Notice: No record exists for student \"" + key + "\".");
        }
    }

    // Utility helper to clear up current storage snapshot logs
    public void displayGradeBook() {
        System.out.println("\n=== GradeBook Overview (Total Records: " + gradeMap.size() + ") ===");
        if (gradeMap.isEmpty()) {
            System.out.println("[The map contains no records]");
        } else {
            // Iterating over entry sets for clean print formats
            for (Map.Entry<String, String> entry : gradeMap.entrySet()) {
                System.out.println("Student: " + entry.getKey() + " \t| Grade: " + entry.getValue());
            }
        }
        System.out.println("==================================================\n");
    }

    // ==========================================
    // EXECUTION RUN
    // ==========================================
    public static void main(String[] args) {
        HashMapImplementation manager = new HashMapImplementation();

        // 1. Testing Add Actions
        System.out.println("--- Executing Add Records ---");
        manager.addOrUpdateGrade("Teja Rohith", "A+");
        manager.addOrUpdateGrade("Sai Charan", "O");
        manager.addOrUpdateGrade("Prasad Kodi", "A");
        manager.displayGradeBook();

        // 2. Testing Retrieval Actions
        System.out.println("--- Executing Retrieval Operations ---");
        manager.retrieveGrade("Sai Charan");
        manager.retrieveGrade("Unknown Student"); // Missing key test
        System.out.println();

        // 3. Testing Update Actions (Same Key, New Value)
        System.out.println("--- Executing Update Operations ---");
        manager.addOrUpdateGrade("Teja Rohith", "O"); // Overwriting previous "A+"
        manager.displayGradeBook();
    }
}