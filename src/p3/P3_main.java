package p3;

import java.util.Arrays;

public class P3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//int[] input = {1,-4,-5,5,-2};
		int[] input = {1,-4,-5,4,-2};
		System.out.println(methode(input));
		
		int[] a = {1,4,5};
		System.out.println(
				"Input: " + Arrays.toString(a) + " Out: " + methode(a) + " Korrigiert: " + secondHighestAbs(a)
				);
		
		int[] b = {1, -4, 5, 4};
		System.out.println(
				"Input: " + Arrays.toString(b) + " Out: " + methode(b) + " Korrigiert: " + secondHighestAbs(b)
				);
		
		int[] c = {2, 2, 2, -2};
		System.out.println(
				"Input: " + Arrays.toString(c) + " Out: " + methode(c) + " Korrigiert: " + secondHighestAbs(c)
				);
		
		int[] d = {1, 10, 10};
		System.out.println(
				"Input: " + Arrays.toString(d) + " Out: " + methode(d) + " Korrigiert: " + secondHighestAbs(d)
				);
		
		int[] e = {1, -4, 10};
		System.out.println(
				"Input: " + Arrays.toString(e) + " Out: " + methode(e) + " Korrigiert: " + secondHighestAbs(e)
				);
		
		int[] f = {};
		System.out.println(
				"Input: " + Arrays.toString(f) + " Out: " + methode(f) + " Korrigiert: " + secondHighestAbs(f)
				);
	}
	
	/*
	 * - Hat das Array mindestens 2 Einträge, so wird der betraglich zweitgrößte Wert unverändert zurück gegeben. 
	 * Kommt der betraglich zweitgrößte Wert sowohl negativ als auch positiv vor, 
	 * dann soll der positive Wert zurückgegeben werden.
	 * – Ist ein betraglich zweitgrößter Wert nicht bestimmbar (da kämen einige Beispiele in Betracht), 
	 * so soll der Wert -1 zurückgegeben werden.
	 *  Beispiel 1: Bei Input [1,-4,-5,5,-2] soll der Wert -4 zurück gegeben werden.
	 *  Beispiel 2: Bei Input [1,-4,-5,4,-2] soll der Wert 4 zurück gegeben werden.
	 */
	
	/*
	 * Diese Methode soll angeblich das zweitgroesste Element heraussuchen
	 */
	public static int methode(int[] a) {
		int max = -1;
		int k = a.length - 1; //a.length wäre korrekte Grenze für Schleife
		
		for (int i = 0; i < k; i++) {
			for (int j = 0; j < k; j++) {  //Array-Grenzen sind identisch, Vergleich mit sich selbst bei k-1
				if (a[j] > a[i]) {  //es werden nur zwei Werte nebeneinander verglichen
					max = a[j];
				}
			}
		}
		return max;
	}
	
	//korrigierte Methode
	public static int secondHighestAbs(int[] a) {
		//weniger als 2 Elementen ex. kein 2. groesstes
		if (a.length < 2) {
			return -1;
		}
		
		//bestimme Betraege
		int[] absA = new int[a.length];
		
		for (int i=0; i < absA.length; i++) {
			absA[i] = abs(a[i]);			//absA bekommt Betraege vom ursprünglichen Array a
		} 
		
		//bestimme betragsmeassig (zweitgroesstes) Maximum
		int max = absA[0];
		int max2 = absA[0];
		
		for (int i=1; i< absA.length; i++) {
			if (absA[i]> max) {				//neues Element groesser als aktuelles max
				max2 = max;
				max = absA[i];
			} else if (absA[i] < max && absA[i] > max2) {	//neues Element liegt zwischen max2 und max
				max2 = absA[i];
			}
			
		}
		
		//falls alle Elemente betragsmeassig gleich groß, ex. kein 2. groesstes, 
		//andernfalls schon, da hier laenge >= 2
		
		if (max2 == max) {
			return -1;
		}
		
		//falls result unveraendert in a vorkommt (positiver Wert enthalten),
		//gib es zurueck, sonst -result
		
		for (int i=0; i< a.length; i++) {
			if (a[i] == max2) {
				return max2;
			}
		}
		
		return -max2;		//wenn negativ, dann positiven Wert zurückgeben
		
	}

	public static int abs(int a) {
		if (a < 0) {
			a = -a;
		}
		return a;
			
	}

}
