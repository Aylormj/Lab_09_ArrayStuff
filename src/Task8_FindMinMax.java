import java.util.Random;

public class Task8_FindMinMax {
    public static void main(String[] args) {

        int[] dataPoints = new int[100];
        Random rnd = new Random();

        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rnd.nextInt(100) + 1;
        }

        int min = dataPoints[0];
        int max = dataPoints[0];

        for (int val : dataPoints) {
            if (val < min)
                min = val;
            if (val > max)
                max = val;
        }

        System.out.println("The minimum value is: " + min);
        System.out.println("The maximum value is: " + max);
    }
}
