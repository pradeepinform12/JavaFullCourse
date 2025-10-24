package array;

import java.util.Arrays;
import java.util.Scanner;

class A {

	/*
	 * Array ===> Array is an object in java , which contains similar type
	 * of data in a configours memory locations.
	 * ---------------------------------------------------------------
	 * 1- data-type[] variable-name;
	 * 2- data-type variable-name[]={12,12,45,14,6,4,8};
	 * 3- int a[] = new int[5];
	 * 4- Note ==> Array index start with 0;
	 * ----------------------------------------------------------------
	 * 
	 * ----------------------Array Type------------------------
	 * 1) 1D Array
	 * 2) 2D Array
	 * 
	 */

	// 1D Array

	public static void main(String[] args) {
		int a[] = { 5, 4, 8, 7, 9, 6, 4, 5, 2, 11, 44, 55, };
		// int a[] = new int[5];
		System.out.println("Enter Array Element:");
		// System.out.println(a[8]);
		Scanner s = new Scanner(System.in);
		for (int i = 0; i < 5; i++) {
			a[i] = s.nextInt();
		}

		Arrays.sort(a);
		System.out.println("\nArray Elements");
		for (int b : a) {
			System.out.println(b);
		}

	}

}

/**
 * Array2DElement
 */
class Array2DElement {

	public static void main(String[] args) {
		int a[][] = new int[2][2];
		System.out.println("Enter Array Elements:");
		Scanner s = new Scanner(System.in);
		for (int i = 0; i < 2; i++) {
			for (int j = 0; j < 2; j++) {
				a[i][j] = s.nextInt();
			}

		}
		System.out.print("\nMetrix Elements:\n");
		for (int i = 0; i < 2; i++) {
			for (int j = 0; j < 2; j++) {
				System.out.print(a[i][j] + "  ");
			}
			System.out.println();

		}

	}

}
