package piyayotai.suppanat.lab5;

import java.util.Arrays;

public class RecursiveMethods {
	/**
 	* Recursively finds the sum of digits in a number.
 	* Example: For the number 123, the answer is 1+2+3 = 6
 	* @param number the input number
 	* @return sum of digits
 	*/
	public static int sumOfDigits(int number) {
		if (number==0){
			return 0 ;
		}
        return number % 10 + sumOfDigits(number / 10); 
	}
   
	/**
 	* Recursively reverses an array between start and end indices.
 	* @param arr the array to reverse
 	* @param start starting index
 	* @param end ending index
 	*/
	 public static void reverseArray(int[] arr, int start, int end) {
		if (start >= end) {
			return;
		}
		int keep = arr[start];
		arr[start] = arr[end];
		arr[end] = keep;
		
		reverseArray(arr, start + 1, end - 1);
	}
	
   
	/**
 	* Recursively checks if an array is palindrome.
 	* @param arr the array to check
 	* @param start starting index
 	* @param end ending index
 	* @return true if palindrome, false otherwise
 	*/
	public static boolean isPalindrome(int[] arr, int start, int end) {
		if (start >= end){
			return true;
		}
		if (arr[start] != arr[end]) {
			return false;
		}
		return isPalindrome(arr, start+1, end-1);
		}
		
   
	public static void main(String[] args) {
    	int number1 = 45;
        int number2 = 12345;

        System.out.println("Sum of Digits in " + number1 + ": " + sumOfDigits(number1));
        System.out.println("Sum of Digits in " + number2 + ": " + sumOfDigits(number2));


		int[] test = {1,2,3,4,5};
        System.out.println("\nOriginal Array" + ":" + Arrays.toString(test));
		reverseArray(test, 0, test.length-1);
        System.out.println("Reversed Array" + ":" + Arrays.toString(test));




		int[] Palindrometest = {1,2,3,2,1};
		int[] NonPalindrometest = {1,2,3,4,5};
		System.out.println("\nTesting Palindrome"+ ": " + Arrays.toString(Palindrometest));
		System.out.println("Is Palindrome"+ ": " + isPalindrome(Palindrometest,0,Palindrometest.length-1));

		System.out.println("\nTesting Palindrome"+ ": " + Arrays.toString(NonPalindrometest));
		System.out.println("Is Palindrome"+ ": " + isPalindrome(NonPalindrometest,0,NonPalindrometest.length-1));


	}
}