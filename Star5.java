/*
QUESTION 1: Square Star Pattern

Take an integer n and print:

Input:
4

Output:

****
****
****
****
*/

import java.util.*;
class Star6{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int m = sc.nextInt();
		for(int i = 1; i<=n; i++){
			for(int j = 1; j<=i; j++){
				System.out.print(i);
			}
			System.out.println();
		}
	}	
}


