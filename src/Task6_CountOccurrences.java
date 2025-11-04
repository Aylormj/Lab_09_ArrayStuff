import java.util.Random;
import java.util.Scanner;

public class Task6_CountOccurrences {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        Random rnd = new Random();
        int[] dataPoints = new int[100];

        // fill array with random 1–100
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rnd.nextInt(100) + 1;
        }

        // ask user for number
        System.out.print("Enter a number between 1 and 100: ");
        int userValue = in.nextInt();

        // count how many times it appears
        int count = 0;
        for (int val : dataPoints) {
            if (val == userValue)
                count++;
        }

        System.out.println("The value " + userValue + " was found " + count + " times in the array.");
    }
}
