import java.util.Scanner;

public class ddd {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int hours;
		int minutes;
		int hoursToMinutes;
		int minutesLeft;

		do {
			String[] partes = sc.next().split(":");
			hours = Integer.parseInt(partes[0]);
			minutes = Integer.parseInt(partes[1]);

			hoursToMinutes = hours * 60;

			if (hoursToMinutes + minutes != 0) {
				minutesLeft = 1440 - (hoursToMinutes + minutes);
				System.out.println(minutesLeft);
			}
		} while (hoursToMinutes + minutes != 0);

		sc.close();
	}

}
