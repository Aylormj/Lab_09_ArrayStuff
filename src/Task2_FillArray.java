import java.util.Random;

public class Task2_FillArray {
    public static void main(String[] args) {

        int[] dataPoints = new int[100];
        Random rnd = new Random();

        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rnd.nextInt(100) + 1; // random 1–100
        }

        System.out.println("Array filled with random numbers between 1 and 100.");
    }
}
