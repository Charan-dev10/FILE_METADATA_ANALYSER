import java.io.*;
import java.util.*;

public class filemetadatanalyser {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("========================================");
        System.out.println("       FILE METADATA ANALYSER");
        System.out.println("========================================");

        System.out.print("Enter file path: ");
        String filePath = scanner.nextLine();

        File file = new File(filePath);

        if (!file.exists()) {
            System.out.println();
            System.out.println("Error: File not found.");
            scanner.close();
            return;
        }

        if (!file.isFile()) {
            System.out.println();
            System.out.println("Error: The given path is not a file.");
            scanner.close();
            return;
        }

        try {

            // ========================================
            // VARIABLES
            // ========================================

            int lineNumber = 0;
            int blankLines = 0;
            int contentLines = 0;

            int totalWords = 0;

            int totalCharacters = 0;
            int letters = 0;
            int digits = 0;
            int spaces = 0;
            int specialCharacters = 0;

            int longestLineLength = 0;
            int longestLineNumber = 0;
            String longestLine = "";

            Map<String, Integer> wordFrequency =
                    new HashMap<>();

            // ========================================
            // READ FILE
            // ========================================

            BufferedReader reader =
                    new BufferedReader(new FileReader(file));

            String line;

            while ((line = reader.readLine()) != null) {

                lineNumber++;

                // ====================================
                // LINE ANALYSIS
                // ====================================

                if (line.trim().isEmpty()) {

                    blankLines++;

                } else {

                    contentLines++;

                    // =================================
                    // LONGEST LINE
                    // =================================

                    if (line.length() > longestLineLength) {

                        longestLineLength = line.length();
                        longestLineNumber = lineNumber;
                        longestLine = line;
                    }

                    // =================================
                    // WORD ANALYSIS
                    // =================================

                    String[] words =
                            line.trim().split("\\s+");

                    totalWords += words.length;

                    for (String word : words) {

                        // Remove punctuation
                        word = word.replaceAll(
                                "[^a-zA-Z0-9]",
                                ""
                        );

                        // Convert to lowercase
                        word = word.toLowerCase();

                        if (!word.isEmpty()) {

                            wordFrequency.put(
                                    word,
                                    wordFrequency.getOrDefault(word, 0) + 1
                            );
                        }
                    }

                    // =================================
                    // CHARACTER ANALYSIS
                    // =================================

                    for (int i = 0; i < line.length(); i++) {

                        char ch = line.charAt(i);

                        totalCharacters++;

                        if (Character.isLetter(ch)) {

                            letters++;

                        } else if (Character.isDigit(ch)) {

                            digits++;

                        } else if (Character.isWhitespace(ch)) {

                            spaces++;

                        } else {

                            specialCharacters++;
                        }
                    }
                }
            }

            reader.close();

            // ========================================
            // FILE INFORMATION
            // ========================================

            System.out.println();

            System.out.println("---------- FILE INFORMATION ----------");

            System.out.println(
                    "File Name     : " + file.getName()
            );

            System.out.println(
                    "File Type     : " + getFileExtension(file.getName())
            );

            System.out.println(
                    "File Size     : " + file.length() + " bytes"
            );

            System.out.println(
                    "File Path     : " + file.getAbsolutePath()
            );

            System.out.println(
                    "Last Modified : " + new Date(file.lastModified())
            );

            // ========================================
            // LINE ANALYSIS
            // ========================================

            System.out.println();

            System.out.println("---------- LINE ANALYSIS ----------");

            System.out.println(
                    "Total Lines   : " + lineNumber
            );

            System.out.println(
                    "Blank Lines   : " + blankLines
            );

            System.out.println(
                    "Content Lines : " + contentLines
            );

            // ========================================
            // WORD ANALYSIS
            // ========================================

            System.out.println();

            System.out.println("---------- WORD ANALYSIS ----------");

            System.out.println(
                    "Total Words  : " + totalWords
            );

            System.out.println(
                    "Unique Words : " + wordFrequency.size()
            );

            System.out.println();

            System.out.println("Word Frequency:");

            for (Map.Entry<String, Integer> entry :
                    wordFrequency.entrySet()) {

                System.out.println(
                        entry.getKey() + " : " + entry.getValue()
                );
            }

            // ========================================
            // CHARACTER ANALYSIS
            // ========================================

            System.out.println();

            System.out.println(
                    "---------- CHARACTER ANALYSIS ----------"
            );

            System.out.println(
                    "Total Characters   : " + totalCharacters
            );

            System.out.println(
                    "Letters            : " + letters
            );

            System.out.println(
                    "Digits             : " + digits
            );

            System.out.println(
                    "Spaces             : " + spaces
            );

            System.out.println(
                    "Special Characters : " + specialCharacters
            );

            // ========================================
            // LONGEST LINE
            // ========================================

            System.out.println();

            System.out.println(
                    "---------- LONGEST LINE ----------"
            );

            System.out.println(
                    "Line Number : " + longestLineNumber
            );

            System.out.println(
                    "Length      : " + longestLineLength
            );

            System.out.println(
                    "Content     : " + longestLine
            );

            // ========================================
            // COMPLETED
            // ========================================

            System.out.println();

            System.out.println("========================================");
            System.out.println("       ANALYSIS COMPLETED");
            System.out.println("========================================");

        } catch (IOException e) {

            System.out.println();
            System.out.println(
                    "Error reading file: " + e.getMessage()
            );

        } finally {

            scanner.close();
        }
    }

    // ============================================
    // GET FILE EXTENSION
    // ============================================

    public static String getFileExtension(String fileName) {

        int index = fileName.lastIndexOf('.');

        if (index > 0 && index < fileName.length() - 1) {

            return fileName.substring(index);
        }

        return "No extension";
    }
}