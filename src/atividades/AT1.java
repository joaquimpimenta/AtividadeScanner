package atividades;
import java.util.Scanner;

public class AT1 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Digite o seu nome: ");
		String nome = scanner.nextLine();
		
		System.out.println("Bom dia! " + nome);
		
		scanner.close();
	}
}
