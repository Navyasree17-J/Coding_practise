import java.util.*;
class ElectricityBill{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int units = sc.nextInt();
		int bills;
		if(units <= 100){
			bills = units *1;
		}else if(units <= 200){
			bills = units * 2;;
		}else{
			bills = units * 3;
		}
		System.out.println(bills);
	}
}