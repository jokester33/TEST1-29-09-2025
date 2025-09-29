package q2;

import java.util.Scanner;
public class RunApplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Prompting the user for input
        System.out.print("The cricketer name: ");
        String batsman = sc.nextLine();

        System.out.print("Enter the stadium: ");
        String stadium = sc.nextLine();

        System.out.print("Enter the total runs scored by " + batsman + " at " + stadium + ": ");
        int runs = sc.nextInt();

        // Creating  CricketRunsScored object
        CricketRunsScored report = new CricketRunsScored(batsman, stadium, runs);

        // Printing  report
        report.printReport();
    }
}
