package atividades;
import java.util.Scanner;

public class AT5 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Digite um nome: ");
		String nome = scanner.nextLine();
		
		System.out.println("Digite o segundo nome: ");
		String seg_nome = scanner.nextLine();
		
		System.out.println("Digite o terceiro nome: ");
		String terc_nome = scanner.nextLine();
		
		System.out.println("Boa tarde a todos!!!");
		System.out.println(nome + " | " + seg_nome + " | " +  terc_nome);
		
		scanner.close();
	}
}
