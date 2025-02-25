import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class StatsCalculator {
    // Function to calculate mean
    public static double calculateMean(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return (double) sum / arr.length;
    }

    // Function to calculate median
    public static double calculateMedian(int[] arr) {
        Arrays.sort(arr);
        int n = arr.length;
        if (n % 2 == 0) {
            return (arr[n / 2 - 1] + arr[n / 2]) / 2.0;
        } else {
            return arr[n / 2];
        }
    }

    // Function to calculate mode
    public static int calculateMode(int[] arr) {
        HashMap<Integer, Integer> frequencyMap = new HashMap<>();
        int maxFrequency = 0;
        int mode = arr[0];

        for (int num : arr) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
            if (frequencyMap.get(num) > maxFrequency) {
            }
        }
        return mode;
    }

    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 4, 5, 6, 4, 2};

        double mean = calculateMean(numbers);
        double median = calculateMedian(numbers);
        int mode = calculateMode(numbers);

        System.out.println("Mean:" + mean);
        System.out.println("Media: " + median);
        System.out.println("Mode: " + mode);
    }
}
