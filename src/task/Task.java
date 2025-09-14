package task;

import java.io.*;
import java.util.*;

public class Task {

	static int[] readArray(String fileName) {
		try {
			Scanner file = new Scanner(new File(fileName));
			int[] array = new int[10000];
			int i = 0;
			while (file.hasNextInt()) {
				array[i++] = file.nextInt();
			}
			file.close();
			return Arrays.copyOf(array, i);
		} catch (FileNotFoundException e) {
			return null;
		}
	}

	static void showArray(int[] array) {

		for (int i = 0; i < array.length; i++) {

			if (getMinElement(array) == array[i]) {
				System.out.print(array[i] + "*" + "\t");
			} else if (getMaxElement(array) == array[i]) {
				System.out.print(array[i] + "*" + "\t");
			} else {
				System.out.print(array[i] + "\t");
			}
			if (i % 10 == 9) {
				System.out.println();
			}

		}
		if (array.length % 10 != 0) {
			System.out.println();
		}
	}

	static double getAverage(int[] array) {
		double n = 0, sum = 0;
		for (int i = 0; i < array.length; i++) {
			sum = array[i] + sum;
			n++;
		}
		return sum / n;
	}

	static int getMinElement(int[] array) {
		int minElement = array[0];
		for (int i = 0; i < array.length; i++) {
			if (array[i] < minElement) {
				minElement = array[i];	
			}
		}
		return minElement;
	}
	
	static int getMinIndex(int[] array) {
		int minIndex = 0;
		int minElement = array[0];
		for (int i = 0; i < array.length; i++) {
			if (array[i] < minElement) {
				minElement = array[i];	
				minIndex = i;
			}
		}
		return minIndex;
	}

	static int getMaxElement(int[] array) {
		int maxElement = array[0];
		for (int i = 0; i < array.length; i++) {
			if (array[i] > maxElement) {
				maxElement = array[i];
			}
		}
		return maxElement;
	}
	
	static int getMaxIndex(int[] array) {
		int maxIndex = 0;
		int maxElement = array[0];
		for (int i = 0; i < array.length; i++) {
			if (array[i] > maxElement) {
				maxElement = array[i];
				maxIndex = i;
			}
		}
		return maxIndex;
	}

	static boolean isAscending(int[] array) {
		for (int i = 0; i < array.length - 1; i++) {
			if (array[i] > array[i + 1]) {
				return false;
			}
		}
		return true;
	}

	static int[] randomArray(int size, int min, int max) {

		Random rand = new Random();
		int[] array = new int[size];
		for (int i = 0; i < size; i++) {
			int r = rand.nextInt(max - min + 1) + min;
			array[i] = r;

		}
		return array;
	}

	static boolean writeArray(int[] array, String fileName) {
		try {
			PrintWriter file = new PrintWriter(new FileWriter(fileName));
			for (int i = 0; i < array.length; i++) {
				file.println(array[i]);
			}
			file.close();
			return true;

		} catch (IOException e) {
			return false;
		}
	}

	public static void main(String[] args) {
		int[] a = readArray("../LD1_Umbrasko_Ds/bin/task/source.txt");

		if (a == null) {
			System.out.println("Fault to read file source.txt");
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter array size");
			int size = sc.nextInt();
			do {
				if (size > 10000) {
					System.out.println("Please enter value less than 10000");
					size = sc.nextInt();
				}
			} while (size > 10000);
			int[] b = randomArray(size, -10000, 10000);
			writeArray(b, "../LD1_Umbrasko_Ds/bin/task/result.txt");
			showArray(b);
			System.out.printf("Average = %.2f\n", getAverage(b));
			System.out.printf("Min element and index = %d [%d]\n", getMinElement(b), getMinIndex(b));
			System.out.printf("Max element and index = %d [%d]\n", getMaxElement(b), getMaxIndex(b));
			System.out.print("Ascending: " + isAscending(b));
			sc.close();
		} else {
			showArray(a);
			System.out.printf("Average = %.2f\n", getAverage(a));
			System.out.printf("Min element and index = %d [%d]\n", getMinElement(a), getMinIndex(a));
			System.out.printf("Max element and index = %d [%d]\n", getMaxElement(a), getMaxIndex(a));
			System.out.print("Ascending: " + isAscending(a));
		}

	}

}