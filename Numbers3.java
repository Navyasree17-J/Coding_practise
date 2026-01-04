/*
Q4: Multiplication Table of a Number
*/

import java.util.*;
class Numbers3{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		for(int i = 0; i <= 10; i++){
			System.out.println(n * i);
		}
	}
}
