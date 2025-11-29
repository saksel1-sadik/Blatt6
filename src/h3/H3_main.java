package h3;

import java.util.Arrays;

public class H3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] a = { 1, 2, 3 };
		int[] b = { 1, 2, 4 };
		int[] c = { 1, 3, 2 };
		int[] d = { 1, 2 };
		int[] e = { 1, 2, 3 };
		int[] f = { 1, 1, 2 };
				
		System.out.println(compareArraysVal (a,c));

	}
	
	
	/*
	 * Die Methode compareArraysVal gibt genau dann den Wert true zurück, 
	 * wenn die Werte, die in den beiden übergeben Arrays enthalten sind, 
	 * gleich sind und auch gleich oft vorkommen. 
	 * Die Reihenfolge der Werte spielt hier keine Rolle.
	 * 
	 * Beispiele und Hinweise:
	 * Es sei a={1,2,3}, b={1,2,4}, c={1,3,2}, d={1,2}, e={1,2,3} und f={1,1,2}.
	 * Dann ist der Rückgabewert von compareArraysVal nur dann true, 
	 * wenn entweder a und c, oder a und e, oder c und e 
	 * bzw. wenn c und a, oder e und a, oder e und c eingegeben wurden 
	 * oder das gleiche Array zweimal übergeben wurde.
	 * 
	 * Tipp: 
	 * Wenn Sie sich eine beliebige Zahl aus einem der beiden übergebenen Arrays anschauen,
	 * überlegen Sie sich, wie Sie feststellen können, wie oft diese Zahl in beiden Arrays vorkommt. 
	 * Wenn Sie sich diesen Grundgedanken überlegt haben, ist es bis zur Lösung nicht mehr weit.
	 */
	
	public static boolean compareArraysVal (int[] a, int[] b) {

	    if (a.length != b.length)
	        return false;

	    int[] c = new int[a.length];
	    int[] d = new int[b.length];

	    // Häufigkeiten zählen
	    for (int i = 0; i < a.length; i++) {
	        for (int j = 0; j < a.length; j++) {
	            if (a[i] == a[j]) c[i]++;
	            if (b[i] == b[j]) d[i]++;
	        }
	    }

	    // Vergleich der Werte + Häufigkeiten
	    for (int i = 0; i < a.length; i++) {
	        boolean found = false;

	        for (int j = 0; j < b.length; j++) {
	            if (a[i] == b[j] && c[i] == d[j]) {
	                found = true;
	                break;
	            }
	        }

	        if (!found)
	            return false;
	    }
	    
	    System.out.println(Arrays.toString(a)); 
	    System.out.println(Arrays.toString(b)); 
	    System.out.println(Arrays.toString(c)); 
	    System.out.println(Arrays.toString(d));

	    return true;
	}

	
	public static boolean compareArraysValues(int[] a, int[] b) {
	    
	    // Wenn die Längen unterschiedlich sind, können sie nicht gleich sein
	    if (a.length != b.length) {
	        return false;
	    }

	    // Merker-Array für bereits geprüfte Elemente in b
	    boolean[] used = new boolean[b.length];

	    // Jedes Element aus a prüfen
	    for (int i = 0; i < a.length; i++) {
	        boolean found = false;

	        // Passendes Element in b suchen
	        for (int j = 0; j < b.length; j++) {
	            if (!used[j] && a[i] == b[j]) {
	                used[j] = true;   // dieses Element wurde benutzt
	                found = true;
	                break;
	            }
	        }

	        // Wurde kein passendes Element gefunden → Arrays sind nicht gleich
	        if (!found) {
	            return false;
	        }
	    }

	    // Alle Werte passen inkl. Häufigkeit
	    return true;
	}

}
