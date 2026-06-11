package problems;

import java.util.Scanner;

public class Problem9_PalindromeNumber {

	public static boolean isPalindrome(int x) {
		if (x < 0 || x % 10 == 0 && x != 0) {
			return false;
		}
		int rev = 0;
		while (x > rev) {
			int rem = x % 10;
			rev = rev * 10 + rem;
			x /= 10;

		}

		return x == rev || x == rev / 10;
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number to check palindrome");
		int num = sc.nextInt();
	System.out.println(isPalindrome(num));	

	}
}
