package aprendendoFor;

import java.util.Scanner;

public class Exercício001 {

	public static void main(String[] args) {
		
		Scanner ler = new Scanner(System.in);

		for (int i = 2; i <= 20; i+= 2) {
			System.out.println(i);
		}
		ler.close();
	}

}
