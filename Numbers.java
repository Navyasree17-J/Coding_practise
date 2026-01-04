/*
Q1: Print Numbers from 1 to N


import java.util.*;
class Numbers{
	public static void main(String[] args){
		System.out.println("Print numbers 1 to N: ");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		for(int i=1; i<=n; i++){
			System.out.println(i);
		}
	}
}
*/

import java.util.*;
class Numbers{
	public static void main(String[] args){
		System.out.println("Print numbers 1 to N: ");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int i = 1;
		while(i<=n){
			System.out.println(i);
			i++;
		}
	}
}