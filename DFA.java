package automata;
import java.util.Scanner;

public class DFA {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.print("Input: ");
		String input = scan.nextLine().trim();
		
		String state = "q0";
		
		for (char c : input.toCharArray()) {
			if(c != '0' && c != '1') {
				System.out.println("Invalid input. Please use binary string.");
				return;
			}
			
			switch(state) {
			case "q0":
				if (c == '0') state = "q1";
				else state = "q0";
				break;
				
			case "q1":
				if (c == '0') state = "q1";
				else state = "q2";
				break;
				
			case "q2":
				if (c == '0') state = "q1";
				else state = "q0";
				break;
			}
		}
		
		if (state.equals("q2")) {
			System.out.println("Output: Accepted");
		} else {
			System.out.println("Output: Rejected");
		}
		scan.close();
	}

}
