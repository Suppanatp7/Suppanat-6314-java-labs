package piyayotai.suppanat.lab5;

import java.util.Arrays;

/**
 * A utility class that provides methods for analyzing arrays of numbers.
 * @author [Suppanat Piyayotai 673040631-4]
 * @version 1.0
 */
public class NumberAnalyzer {
    /**
     * Finds both the minimum and maximum values in an array.
     * @param numbers the array to analyze
     * @return an array of two elements where index 0 is minimum and index 1 is maximum
     */
    public static int[] findMinMax(int[] numbers) {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for (int number : numbers) {
            if (number < min) {
                min = number;
            }
            if (number > max) {
                max = number;
            }
        }
        return new int[]{min, max};
    }
   
    /**
     * Calculates the running average of numbers up to each position.
     * For example: input [1,2,3] returns [1.0, 1.5, 2.0]
     * @param numbers the input array
     * @return array of running averages
     */
    public static double[] calculateRunningAverages(int[] numbers) {
        double[] runningAverages = new double[numbers.length];
        double sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
            runningAverages[i] = sum / (i + 1);
        }
        return runningAverages;
    }
   
    /**
     * Checks if the array is sorted in ascending order.
     * @param numbers the array to check
     * @return true if sorted, false otherwise
     */
    public static boolean isSorted(int[] numbers) {
        for (int i = 0; i < numbers.length - 1; i++) {
            if (numbers[i] > numbers[i + 1]) {
                return false;
            }
        }
        return true;
    }
   
    public static void main(String[] args) {
        // Test data
        int[] numbers1 = {4, 2, 7, 1, 9};
        int[] numbers2 = {1, 2, 3, 4, 5};
        
        // Testing findMinMax
        int[] minMax = findMinMax(numbers1);
        System.out.println("Testing with arrays: "+ Arrays.toString(numbers1));
        System.out.println("Minimum value: " + minMax[0]);
        System.out.println("Maximum value: " + minMax[1]);
        System.out.println("\n");
        
        // Testing calculateRunningAverages
        double[] averages = calculateRunningAverages(numbers1);
        System.out.println("Running averages:");
        for (int i = 0; i < averages.length; i++) {
            System.out.println("Position " + i + ": " + averages[i]);
        }
        
        // Testing isSorted
        System.out.println("\n");
        System.out.println("Testing if arrays are sorted:");
        System.out.println(Arrays.toString(numbers1));
        System.out.println("numbers1 is sorted: " + isSorted(numbers1));
        System.out.println(Arrays.toString(numbers2));
        System.out.println("numbers2 is sorted: " + isSorted(numbers2));
    }
}
