import java.util.*;

public class siete_picos {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		while (sc.hasNext()) {
			int subidas = sc.nextInt();
			
			if (subidas == 0) {
				break;
			}
			
			int[] alturas = new int[subidas];
			
			for (int i = 0; i < subidas; i++) {
				int altura = sc.nextInt();
				alturas[i] = altura;
			}

			int picos = 0;

			for (int i = 0; i < alturas.length; i++) {
				if (i == 0) {
					if (alturas[0] > alturas[alturas.length - 1] && alturas[0] > alturas[1]) {
						picos++;
					}
				} else if (i == alturas.length - 1) {
					if (alturas[alturas.length - 1] > alturas[0]
							&& alturas[alturas.length - 1] > alturas[alturas.length - 2]) {
						picos++;
					}
				} else {
					if (alturas[i] > alturas[i - 1] && alturas[i] > alturas[i + 1]) {
						picos++;
					}
				}
			}
			System.out.println(picos);
		}

		sc.close();

	}

}
