package h2;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] a = {1,2,3};
		int[] b = {1,2,4};
		int[] c={1,3,2};
		int[] d={1,2};
		int[] e={1,2,3};
				
		System.out.println(compareArrays (e, a));
	}
	
	/*
	 * Die Methode compareArrays gibt genau dann den Wert true zurück, 
	 * wenn die Werte, die in den beiden übergebenen Arrays enthalten sind, 
	 * gleich sind und gleich oft vorkommen und in der gleichen Reihenfolge in den jeweiligen Arrays enthalten sind.
	 * Beispiel: 
	 * Es sei a={1,2,3}, b={1,2,4}, c={1,3,2}, d={1,2} und e={1,2,3}. 
	 * Dann ist der Rückgabewert von compareArrays false, mit Ausnahme von compareArrays(a,e) bzw.
	 * compareArrays(e,a) bzw. Aufrufen, in denen das gleiche Array zweimal als Übergabeparameter eingegeben wird.
	 */
	
	public static boolean compareArrays (int[] a, int[] b) {

		if (a.length != b.length)
			return false;
		
		for (int i=0; i<a.length; i++) {
			if (a[i] != b[i])
					return false;
		}
		return true;
	}

}
