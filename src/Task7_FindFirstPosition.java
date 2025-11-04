import java.util.Random;
import java.util.Scanner;

public class Task7_FindFirstPosition {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int[] dataPoints = new int[100];
        Random rnd = new Random();

        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rnd.nextInt(100) + 1;
        }

        System.out.print("Enter a number between 1 and 100 to search for: ");
        int searchValue = in.nextInt();

        boolean found = false;
        int position = -1;

        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == searchValue) {
                found = true;
                position = i;
                break;
            }
        }

        if (found)
            System.out.println("The value " + searchValue + " was found at index " + position + ".");
        else
            System.out.println("The value " + searchValue + " was not found in the array.");
    }
}
