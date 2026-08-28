import java.io.BufferedReader;
import java.io.BufferedWriter; 
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
 
public class GradeAnalyzer {
 
    public static void main(String[] args) {
        // Step 1: read scores from file
        int[] invalidCount = new int[1];
        ArrayList<Integer> scores = readScores("scores.txt", invalidCount);

        // Step 2: calculate statistics

        if (scores.isEmpty()) {
            System.out.println("No valid scores found. Nothing to report.");
            return;
        }

        double avg = calculateAverage(scores);
        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;

        for (int i = 0; i < scores.size(); i++) {
            int score = scores.get(i);

            if (low > score) {
                low = score;
            }

            if (high < score) {
                high = score;
            }
        }

        int countA = 0;
        int countB = 0;
        int countC = 0;
        int countD = 0;
        int countF = 0;

        for (int i = 0; i < scores.size(); i++) {
            int score = scores.get(i);

            if (score >= 90) {
                countA += 1;
            } 
            else if (score >= 80) {
                countB += 1;
            }
            else if (score >= 70) {
                countC += 1;
            }
            else if (score >= 60) {
                countD += 1;
            }
            else countF +=1;
        }

        // Step 3: write and print report
        writeReport(scores, avg, high, low, countA, countB, countC, countD, countF, invalidCount[0], "report.txt");
    }

 
    // Returns a list of valid scores read from the file
    public static ArrayList<Integer> readScores(String filename, int[] invalidCount) {
        // your code here
        ArrayList<Integer> scores = new ArrayList<>();
 
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String trimmed = line.trim();
                if (trimmed.isEmpty()) {
                    System.out.println("Skipping blank line");
                    System.out.println("\n");
                    invalidCount[0]+=1;
                    continue;
                }
                try {
                    scores.add(Integer.parseInt(trimmed));
                } catch (NumberFormatException e) {
                    System.out.println("Skipping invalid value: " + line);
                    System.out.println("\n");
                    invalidCount[0]+=1;
                }
            }
        } catch (IOException e) {
            System.out.println("Could not read file: " + e.getMessage());
        }
        return scores;
    }
 
    // Returns the average of a list of scores, or 0.0 if the list is empty
    public static double calculateAverage(ArrayList<Integer> scores) {
        // your code here
        if (scores.size() == 0) {
            return 0.0;
        }
        int scoreCount = scores.size();
        double scoresum = 0.0;
        for (int n : scores) {
            scoresum += n;
        }
        return scoresum / scoreCount;
    }
 
    // Writes and prints the report
    public static void writeReport(ArrayList<Integer> scores,
                                   double avg, int high, int low, int countA, int countB, int countC, int countD, int countF, int invalidCount, String outputFile) {
        // your code here
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            writer.write("=== Grade Analysis Report ===\n");
            writer.write(String.format("Total scores processed: %d%n", scores.size()));
            writer.write(String.format("Invalid lines skipped:  %d%n", invalidCount));
            writer.write("\n");
            writer.write(String.format("Average score:  %.2f%n", avg));
            writer.write(String.format("Highest score:  %d%n", high));
            writer.write(String.format("Lowest score:   %d%n", low));
            writer.write("\n");
            writer.write("Grade distribution:\n");
            writer.write(String.format("A (90-100):     %d%n", countA));
            writer.write(String.format("B (80-89):      %d%n", countB));
            writer.write(String.format("C (70-79):      %d%n", countC));
            writer.write(String.format("D (60-69):      %d%n", countD));
            writer.write(String.format("F (below 60):   %d%n", countF));
        } catch (IOException e) {
            System.out.println("Could not write file: " + e.getMessage());
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(outputFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Could not read report file: " + e.getMessage());
        }
    }
}