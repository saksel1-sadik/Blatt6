package p1;

public class P1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*
		 * Die Methode squared gibt das Quadrat aus der Summe aus dem übergegebenen Wert und 1 zurück.
		 * Beispiel:
		 * Rückgabewert von squared(8) ist 81, Rückgabewert von squared(-3) ist 4.
		 */
		System.out.println(squared(-3));
	}
	
	public static int squared (int zahl) {
		
		return (zahl + 1) * (zahl +1);
		
	}

}
