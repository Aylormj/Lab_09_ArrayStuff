import java.util.Random;

public class Task4_SumAndAverage {
    public static void main(String[] args) {

        int[] dataPoints = new int[100];
        Random rnd = new Random();

        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rnd.nextInt(100) + 1;
        }

        int sum = 0;
        for (int val : dataPoints) {
            sum += val;
        }

        double avg = (double) sum / dataPoints.length;

        System.out.println("The sum of dataPoints is: " + sum);
        System.out.println("The average of dataPoints is: " + avg);
    }
}
