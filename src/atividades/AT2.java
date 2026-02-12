package atividades;
import java.util.Scanner;

public class AT2 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Digite um numero: ");
		int num = scanner.nextInt();
		scanner.nextLine();
		
		System.out.println("Digite o segundo numero: ");
		int seg_num = scanner.nextInt();
		scanner.nextLine();
		
		System.out.println("A soma dos números digitados: " + (num + seg_num));
		
		scanner.close();
	}
}
