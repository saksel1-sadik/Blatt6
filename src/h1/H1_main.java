package h1;

public class H1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] a = {1,2,3,4};
		int[] b = {4,3,2};
		System.out.println(isMirrorArray (a, b));

	}
	
	/*
	 * Die Methode isMirrorArray gibt genau dann den Wert true zurück, 
	 * wenn die beiden Arrays a und b spiegelbildlich zueinander sind. 
	 * Das bedeutet, dass das eine Array die umgekehrte Variante des anderen ist, 
	 * also das erste Element des einen ist das letzte Element des anderen,
	 * das zweite das vorletzte usw. 
	 * Beispiele und Hinweise:
	 * Es sei a={1,2,3,4}, b={4,3,2,1}, c={2,4,6}, d={6,4,9}. 
	 * Dann ist der Rückgabewert von isMirrorArray false, mit Ausnahme von isMirrorArray(a,b) bzw. isMirrorArray(b,a).
	 */
	
	public static boolean isMirrorArray (int[] a, int[] b) {
		
		//if (a.length != b.length)
			//return false;
		
		int j = b.length - 1;
		for (int i=0; i<a.length; i++) {
			if (a[i] != b[j-i])
					return false;
		}
		return true;
	}

}
