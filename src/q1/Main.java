package q1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Batsmen and Stadiums arrays
        String[] batsmen = {"Jacques Kallis", "Hashim Amla", "AB de Villiers"};
        String[] stadiums = {"KINGSMEAD", "ST GEORGES", "WANDERERS"};

        //Array [batsman][stadium]
        int[][] runs = new int[batsmen.length][stadiums.length];

        System.out.println("SA CRICKETER APPLICATION\n");

        // Taking input for each batsman at each stadium
        for (int j = 0; j < stadiums.length; j++) {
            for (int i = 0; i < batsmen.length; i++) {
                System.out.print("Enter the number runs scored by "
                        + batsmen[i] + " at " + stadiums[j] + ": ");
                runs[i][j] = sc.nextInt();
            }
        }

        System.out.println("\nRUNS SCORED REPORT");
        System.out.println("------------------");

        // Printing  report for each batsman
        for (int i = 0; i < batsmen.length; i++) {
            for (int j = 0; j < stadiums.length; j++) {
                System.out.println(batsmen[i] + " runs scored at "
                        + stadiums[j] + ": " + runs[i][j]);
            }
            System.out.println();
        }

        // Calculating the total per stadium
        int[] stadiumTotals = new int[stadiums.length];
        for (int j = 0; j < stadiums.length; j++) {
            for (int i = 0; i < batsmen.length; i++) {
                stadiumTotals[j] += runs[i][j];
            }
        }

        System.out.println("TOTAL RUNS AT STADIUMS");
        for (int j = 0; j < stadiums.length; j++) {
            System.out.println(stadiums[j] + ": " + stadiumTotals[j]);
        }

        // Finding  stadium with most runs
        int maxRuns = stadiumTotals[0];
        String topStadium = stadiums[0];
        for (int j = 1; j < stadiums.length; j++) {
            if (stadiumTotals[j] > maxRuns) {
                maxRuns = stadiumTotals[j];
                topStadium = stadiums[j];
            }
        }
        System.out.println("\nSTADIUM WITH THE MOST RUNS: " + topStadium);
    }
}
