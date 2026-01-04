/*
QUESTION 3: Eligible to Vote

Take age as input.

Print "Eligible" if age ≥ 18

Else print "Not Eligible"
*/

import java.util.*;
class Eligible{
	public static void main(String[] args){
		System.out.println("Take an age as the input: ");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		if(n >= 18){
			System.out.println("Eligible");
		}else{
			System.out.println("Not eligible");
		}
	}
}