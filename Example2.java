/*

QUESTION 4

Take one integer and print double of that number.

Input:
6

Output:
12
*/

import java.util.*;
class Example2{
	public static void main(String[] args){
		System.out.println("Enter the number: ");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		System.out.println(n+n);
		System.out.println(n*2);
	}
}