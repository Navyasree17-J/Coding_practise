/*
QUESTION 4: Greater of Two Numbers

Take two integers and print the greater number.

Input:

10
25

Output:

25
*/

import java.util.*;
class Greater{
	public static void main(String[] args){
		System.out.println("Take two numbers: ");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int m = sc.nextInt();
		if(n > m){
			System.out.println(n);
		}else{
			System.out.println(m);
		}
	}
}