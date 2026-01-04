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
class Star7{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		for(int i = 1; i<=n; i++){
			for(int j = 1; j<=n-i+1; j++){
				System.out.print(i);
			}
			System.out.println();
		}
	}	
}


