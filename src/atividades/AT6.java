package atividades;
import java.util.Scanner;

public class AT6 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Digite a largura do retângulo: ");
		double largura = scanner.nextDouble();
		
		System.out.println("Digite a altura do retângulo: ");
		double altura = scanner.nextDouble();

		double conta = largura * altura;
		
		System.out.printf("A área do retângulo: %.2f", conta);
		
		scanner.close();
		
	}

}
