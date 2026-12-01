
// Esquema de la entrada: número de casos
import java.util.*;

public class Solution {
	static Scanner in;

	public static void casoDePrueba() {

		int numPrincipal;
		int numAsc = 0;
		int numDesc = 0;
		int[] listaNum = new int[4];
		int intentos = 0;
		int numKaprekar = 6174;
		boolean completado = false;
		//Guardamos el numero
		numPrincipal = in.nextInt();
		// Repetir el calculo hasta que haya llegado al numero Kaprekar
		if (numPrincipal == numKaprekar) {
			completado = true;
			System.out.println(intentos);
		} else {
			while (completado == false) {
				//Meter cada digito del numero en una lista
				for (int i = 3; i >= 0; i--) {
					listaNum[i] = numPrincipal % 10;
					numPrincipal /= 10;
				}
				//Crear lista con digitos de manera Ascendiente (1 -> 9)
				int[] listaNumAsc = Arrays.copyOf(listaNum, 4);
				Arrays.sort(listaNumAsc);
				//Crear lista con digitos de manera Descendiente (9 -> 1)
				int[] listaNumDesc = new int[4];
				for (int i = 0; i < 4; i++) {
					listaNumDesc[i] = listaNumAsc[3 - i];
				}
				//Convertir las listas Asc y Desc en numeros
				for (int i = 0; i < 4; i++) {
					numAsc = (numAsc * 10) + listaNumAsc[i];
					numDesc = (numDesc * 10) + listaNumDesc[i];
				}
				//Calcular el nuevo numero
				numPrincipal = numDesc - numAsc;
				//Condicion si para numeros con digitos identicos
				if (numPrincipal == 0) {
					completado = true;
					intentos = 8;
					System.out.println(intentos);
				} else {
					//Restablecer los numeros Ascendientes y Descendientes
					numAsc = 0;
					numDesc = 0;
					++intentos;
					//Condicion para saber si ya ha llegado al numero Kaprekar
					if (numPrincipal == numKaprekar) {
						completado = true;
						System.out.println(intentos);
					}
				}
			}
		}
		
	} // casoDePrueba

	public static void main(String[] args) {

		in = new Scanner(System.in);

		int numCasos = in.nextInt();
		for (int i = 0; i < numCasos; i++)
			casoDePrueba();

	} // main

} // class Solution
