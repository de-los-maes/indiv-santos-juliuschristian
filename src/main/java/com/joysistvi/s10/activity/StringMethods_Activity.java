package com.joysistvi.s10.activity;

import java.util.Arrays;

public class StringMethods_Activity {
    public static void main(String[] args) {
        //contains(): Checks if "Java Programming" contains the word "Java" (returns true)
        String course = "Java Programming";
        boolean hasJava = course.contains("Java");
        System.out.println("contains(): " + hasJava);

        //endsWith(): Checks if a filename ends with ".java" (returns true)
        String fileName = "StringMethods_Activity.exe";
        boolean endsWithJava = fileName.endsWith(".java");
        System.out.println("endsWith(): " + endsWithJava);

        //startsWith(): Checks if a greeting starts with "Hello" (returns true)
        String greeting = "Good Morning, Student!";
        boolean startsWithHello = greeting.startsWith("Good Morning");
        System.out.println("startsWith(): " + startsWithHello);

        //indexOf(): Finds the starting index of "Code" in "Learn Code Today"
        String motto = "Learn Code Today";
        int codeIndex = motto.indexOf("Code");
        System.out.println("indexOf(): " + codeIndex);

        //trim(): Removes spaces around a string
        String messyInput = "   Clean spacing   ";
        String trimmedText = messyInput.trim();
        System.out.println("trim(): " + trimmedText);

        //replace(): Replaces "bad" with "good" in a sample sentence
        String feedback = "This is a bad habit";
        String updatedFeedback = feedback.replace("bad", "good");
        System.out.println("replace(): " + updatedFeedback);

        //toCharArray(): Converts a word into a char array and prints characters in original order
        String word = "JAVA";
        char[] letters = word.toCharArray();
        System.out.println("toCharArray(): " + Arrays.toString(letters));

        //String.valueOf(): Converts an integer value into a String
        int score = 95;
        String scoreAsText = String.valueOf(score);
        System.out.println("valueOf(): " + scoreAsText);
    }
}