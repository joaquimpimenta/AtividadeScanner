package atividades;
import java.util.Scanner;

public class AT4 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Digite um valor em R$: ");
		double valor = scanner.nextDouble();
		
		double conta = valor / 5;
		
		System.out.printf("O valor digitado em dolar $: %.2f", conta);
		
		scanner.close();
	}

}
