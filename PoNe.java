/*
QUESTION 2: Positive or Negative

Take one integer and print:

"Positive" if number > 0

"Negative" if number < 0

"Zero" if number == 0
*/

import java.util.*;
class PoNe{
	public static void main(String[] args){
		System.out.println("Take an integer: ");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		if(n > 0){
			System.out.println("Positive");
		}else if(n < 0){
			System.out.println("Negative");
		}else{
			System.out.println("Zero");
		}
	}
}