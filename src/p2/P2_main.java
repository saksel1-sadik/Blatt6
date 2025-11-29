package p2;

public class P2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] liste = {1,2,5,6};
		//int[] liste = {7,3,4,3};
		//int[] liste = {7,6};
		
		System.out.println(pairwiseDifferent(liste));
	}
	
	/*
	 * Die Methode pairwiseDifferent gibt genau dann den Wert true zurück, 
	 * wenn alle in someNumbers enthaltenen Zahlen paarweise verschieden sind.
	 * 
	 * • Beispiel 1: Ist someNumbers = {1,2,5,6}, ist der Rückgabewert true.
	 * • Beispiel 2: Ist someNumbers = {7,3,4,3}, ist der Rückgabewert false.
	 * 
	 * Hinweis: 
	 * Eine Menge von Zahlen bezeichnen wir als paarweise verschieden, 
	 * wenn jede Zahl in dieser Menge höchstens einmal vorkommt.
	 */
	
	public static boolean pairwiseDifferent (int[] someNumbers) {
		
		//prüft, ob rechts von i ein gleiches Element existiert
		for (int i=0; i< someNumbers.length-1; i++) {
			for (int j=i+1; j< someNumbers.length; j++) {
				if (someNumbers[i] == someNumbers[j]) {
					return false;
				}
			}
		}
		
		return true;
		
	}

}
