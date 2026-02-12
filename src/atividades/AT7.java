package atividades;
import java.util.Scanner;

public class AT7 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Digite o nome de um produto: ");
		String nome = scanner.nextLine();
		
		System.out.println("Digite o preço do produto: ");
		double preco = scanner.nextDouble();
		
		System.out.println("O nome do produto: " + nome);
		System.out.printf("O preço do produto: %.2f ", preco);
		
		scanner.close();
	}

}
