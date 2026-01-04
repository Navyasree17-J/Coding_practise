/*
QUESTION 1: Even or Odd

Take one integer and print:

"Even" if number is even

"Odd" if number is odd

Input:
7

Output:
Odd
*/

import java.util.*;
class EvOd{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		if(n % 2 == 0){
			System.out.println("Even");
		}else{
			System.out.println("Odd");
		}
	}
}