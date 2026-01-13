package h3;

import java.util.Arrays;

public class H3_main {

	public static int[] mergeSort(int[] a) {

		if (a.length <= 1)
			return a;

		int[] b = new int[a.length / 2];
		int[] c = new int[a.length - b.length];

		for (int i = 0; i < b.length; i++) {
			b[i] = a[i];
		}
		for (int i = 0; i < c.length; i++) {
			c[i] = a[a.length / 2 + i];
		}

		b = mergeSort(b);
		c = mergeSort(c);

		return merge(b, c);
	}

	public static int[] merge(int[] b, int[] c) {

		int[] a = new int[b.length + c.length];

		int h = 0;
		int k = 0;

		for (int i = 0; i < a.length; i++) {
			if (h >= b.length) {
				a[i] = c[k];
				k++;
			} else if (k >= c.length) {
				a[i] = b[h];
				h++;
			} else if (b[h] <= c[k]) {
				a[i] = b[h];
				h++;
			} else {
				a[i] = c[k];
				k++;
			}
		}
		return a;
	}

	public static void main(String[] args) {
		int[] a = { -5, 1, 2, 5, 4, 3, -7, 0, 6, 7, 2 };

		System.out.println(Arrays.toString(mergeSort(a)));
	}
}
