package aulafor;

import java.util.Scanner;

public class TABUADA {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.print("Digite o número que deseja multiplicar: ");
		int numero = ler.nextInt();

		System.out.println(" Tabuada do " + numero);
		ler.close();

		for (int i = 1; i <= 10; i++) {
			int resultado = numero * i;
			System.out.println(numero + " x " + i + " = " + resultado);
		}

	}

}
