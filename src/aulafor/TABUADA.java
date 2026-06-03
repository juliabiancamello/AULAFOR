package aulafor;

import java.util.Scanner;

public class TABUADA {
	public static void main(String[] args) {
	Scanner ler = new Scanner (System.in);
	        
	System.out.print("Mago, digite o número que deseja multiplicar: ");
	int numero = ler.nextInt();
	        
	System.out.println(" Tabuada do " + numero + " ---");
	        
	for (int i = 1; i <= 10; i++) {
	int resultado = numero * i;
	System.out.println(numero + " x " + i + " = " + resultado);
	}
	        
	System.out.println("-----");
	ler.close(); 
	
	}

}
