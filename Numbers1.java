/*
Q2: Print Even Numbers from 1 to N

*/

import java.util.*;
class Numbers1{
	public static void main(String[] args){
		System.out.println("Print numbers 1 to N: ");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		for(int i=1; i<=n; i++){
			if(i%2 == 0){
				System.out.println(i);
			}
		}
	}
}