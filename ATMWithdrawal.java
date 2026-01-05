import java.util.*;
class ATMWithdrawal{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int amount = sc.nextInt();
		int balance = 200000;
		if(amount <= balance){
			System.out.println("Transaction Successful");
		}else{
			System.out.println("Insufficient Balance");
		}
	}
}