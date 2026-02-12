package atividades;
import java.util.Scanner;

public class AT8 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Digite o valor de um nota: ");
		double nota = scanner.nextDouble();
		
		System.out.println("Digite o valor da segunda nota: ");
		double nota_seg = scanner.nextDouble();
		
		double conta = (nota + nota_seg) / 2;
		
		System.out.printf("Média: %.2f", conta);
		
		scanner.close();
	}
}
