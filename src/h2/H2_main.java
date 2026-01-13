package h2;

public class H2_main {

	public static int fibonacci(int n) {
		if (n == 1 || n == 2)
			return 1;
		return fibonacci(n - 1) + fibonacci(n - 2);
	}

	static int[] zwiErgeb = new int[1000];

	public static int fibonacciCashed(int n) {

		if (n == 1 || n == 2)
			return 1;
		if (zwiErgeb[n - 1] != 0) {
			return zwiErgeb[n - 1];
		} 
		
		zwiErgeb[n - 1] = fibonacciCashed(n - 1) + fibonacciCashed(n - 2);
		
		return zwiErgeb[n-1];
	}

	public static int fibonacciSchleife(int n) {

		if (n == 1 || n == 2)
			return 1;

		int a = 1;
		int b = 1;
		int sum = 0;

		for (int i = 3; i <= n; i++) {
			sum = a + b;
			a = b;
			b = sum;
		}

		return sum;
	}

	public static void benchmark(int n) {
		
		zwiErgeb = new int[1000]; 
		
		long start1 = System.nanoTime(); 
		int f1 = fibonacci(n);
		long end1 = System.nanoTime(); 
		System.out.println("fibonacci(n) = " + f1);
		System.out.println("Elapsed nanoseconds (fibonacci): " + (end1 - start1));
		
		long start2 = System.nanoTime(); 
		int f2 = fibonacciCashed(n);
		long end2 = System.nanoTime(); 
		System.out.println("fibonacciCashed(n) = " + f2);
		System.out.println("Elapsed nanoseconds (fibonacciCashed): " + (end2 - start2));
		
		long start3 = System.nanoTime(); 
		int f3 = fibonacciSchleife(n);
		long end3 = System.nanoTime(); 
		System.out.println("fibonacciSchleife(n) = " + f3);
		System.out.println("Elapsed nanoseconds (fibonacciSchleife): " + (end3 - start3));
	}

	public static void main(String[] args) {
		benchmark(20); 
	}
}
