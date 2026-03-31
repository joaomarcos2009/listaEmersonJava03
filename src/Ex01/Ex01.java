package Ex01;

import java.util.Scanner;

public class Ex01 {

	public static void main(String[] args) {
		
		Scanner receba = new Scanner(System.in);
		char option;
		double preco = 0;
		int quantidade;

		System.out.println("Menu Lanchonete");
		System.out.println("a- Café (R$4) ");
		System.out.println("b- Suco (R$6) ");
		System.out.println("c- Refrigerante  (R$10) ");
		System.out.println("ESCOLHA A OPÇAO ");
		option = receba.next().charAt(0);
		System.out.println("Digite a Quantidade");
		quantidade = receba.nextInt();

		switch (option) {
		case 'a':
			preco = 4 * quantidade;
			break;
		case 'b':
			preco = 6 * quantidade;
			break;
		case 'c':
			preco = 10 + quantidade;
			break;
		default:
			System.out.println("opção invalida");

		}
		System.out.println("Total da Compra R$" + preco);
		receba.close();

	}

}

