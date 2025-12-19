package p1;

import java.util.Random;
import java.util.Arrays; 

public class P1_main {
	
	public static int [] randomArray(int x) {
		Random rand = new Random(); 
		int[] result = new int[x];
		
		for (int i = 0; i < x; i++) {
			result[i] = rand.nextInt(); 
		}
		
		return result;
	}
	
	public static int[] randomArray2(int x) {
		Random rand = new Random(); 
		int[] result = new int[x]; 
		
		for (int i = 0; i < x; i++) {
			result[i] = rand.nextInt(x); 
		}
		
		return result;
	}
	
	public static int[] randomArray3() {
		Random rand = new Random(); 
		int[] result = new int[6];
		
		for (int i = 0; i < 6; i++) {
			result[i] = rand.nextInt(21) + 55; 
		}
		
		return result;
	}
	
	public static int[] randomArray4(int n) {
		Random rand = new Random(); 
		int[] result = new int[n + 1]; 
		
		int summe = 0; 
		
		for (int i = 0; i < n; i++) {
			result[i] = rand.nextInt(50) + 1; 
			summe += result[i];
		}
		
		result[n] = summe / n; 
		
		return result;
	}
	
	public static void main(String[] args) {
		System.out.println("--- Test randomArray ---"); 
		System.out.println(Arrays.toString(randomArray(5)));
		
		System.out.println();
		System.out.println("--- Test randomArray2 ---");
		System.out.println(Arrays.toString(randomArray2(5)));
		
		System.out.println();
		System.out.println("--- Test randomArray3 ---");
		System.out.println(Arrays.toString(randomArray3()));
		
		System.out.println();
		System.out.println("--- Test randomArray4 ---");
		System.out.println(Arrays.toString(randomArray4(5)));
		
		System.out.println();
		System.out.println("--- Mehrere Durchläufe randomArray4 ---");
		for (int i = 0; i < 3; i++) {
			System.out.println(Arrays.toString(randomArray4(3)));
		}
	}
}