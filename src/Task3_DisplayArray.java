import java.util.Random;

public class Task3_DisplayArray {
    public static void main(String[] args) {

        int[] dataPoints = new int[100];
        Random rnd = new Random();

        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rnd.nextInt(100) + 1;
        }

        for (int i = 0; i < dataPoints.length; i++) {
            if (i > 0) System.out.print(" | ");
            System.out.print(dataPoints[i]);
        }
        System.out.println();
    }
}
