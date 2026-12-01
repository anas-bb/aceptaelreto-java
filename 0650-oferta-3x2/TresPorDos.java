import java.util.*;

public class TresPorDos {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int suma = 0;
		
		while (sc.hasNextInt()) {
		    int numberBooks = sc.nextInt();
		    int[] arrayPrices = new int[numberBooks];
		    
		    for (int i = 0; i < numberBooks; i++) {
		    	int price = sc.nextInt();
		    	arrayPrices[i] = price;
		    }
		    
		    Arrays.sort(arrayPrices);
		    
		    suma = 0;
		    for (int j = numberBooks - 3; j >= 0; j -= 3) {
                suma += arrayPrices[j];
            }
		    
		    System.out.println(suma);
		}
		
		sc.close();
	}

}
