import java.util.*;
class TrafficSignals{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int input = sc.next().charAt(0);
		if(input == 'R'){
			System.out.println("Stop");
		}else if(input == 'Y'){
			System.out.println("Ready");
		}else if(input == 'G'){
			System.out.println("Go");
		}
	}
}