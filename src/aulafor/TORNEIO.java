package aulafor;

public class TORNEIO {
     public static void main(String[] args) {
	 int n = 10; 
	 int primeiro = 0;
	 int segundo = 1;

	 System.out.println("--- Decifrando os 10 Primeiros Números ---");

	 for (int i = 1; i <= n; i++) {
	 System.out.print(primeiro + " ");

	  int proximo = primeiro + segundo;
	         
	  primeiro = segundo;
	  segundo = proximo;
	   }
	        
	  System.out.println("\n\nRevelação: O código foi descriptografado!");
	    }
	}
