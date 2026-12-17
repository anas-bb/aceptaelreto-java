import java.util.*;

public class senda_pirenaica {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		while (sc.hasNext()) {
			int numEtapas = sc.nextInt();
			
			if (numEtapas == 0) {
				break;
			}
			
			int longEtapas[] = new int[numEtapas];
			
			for (int x = 0; x < numEtapas; x++) {
				int longEtapa = sc.nextInt();
				longEtapas[x] = longEtapa;
			}
			
			for (int i = 0; i < longEtapas.length; i++) {
				int recorridoRestante = longEtapas[i];
				for (int j = i + 1; j < longEtapas.length; j++) {
					recorridoRestante += longEtapas[j];
				}
				System.out.print(recorridoRestante);
				if (i < longEtapas.length - 1) {
					System.out.print(" ");
				}
			}
			
			System.out.println();
		}
		
		sc.close();
	}

}
