package application;

import java.util.Scanner;

public class program {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Quantos números vai ter cada vetor? ");
		int n = sc.nextInt();

		int vectA[] = new int[n];
		int vectB[] = new int[n];
		int vectC[] = new int[n];

		for (int i = 0; i < n; i++) {
			System.out.println("Digite os valores do vetor A: ");
			vectA[i] = sc.nextInt();
		}
		for (int i = 0; i < n; i++) {
			System.out.println("Digite os valores do vetor B: ");
			vectB[i] = sc.nextInt();
		}
		for (int i = 0; i < n; i++) {
			vectC[i] = vectA[i] + vectB[i];
		}
		System.out.println("Vetor Resultante: ");
		for (int i = 0; i < n; i++) {
			System.out.println(vectC[i]);
		}

		sc.close();
	}

}
