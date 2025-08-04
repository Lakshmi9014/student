package org.example;

public class StudentMarks {
    public static void main(String[] args) {
        // Fixed scores for subjects
        int[] scores = {85, 90, 78, 92, 88};

        // Changeable subject names
        String[] subjects = {"Math", "Physics", "Chemistry", "Biology", "English"};

        // Check length match
        if (scores.length != subjects.length) {
            System.out.println("Error: Number of scores and subjects must be equal.");
            return;
        }

        // Print the marks sheet
        System.out.println("===== Student Marks Sheet =====");
        for (int i = 0; i < subjects.length; i++) {
            System.out.println(subjects[i] + ": " + scores[i]);
        }
    }
}

