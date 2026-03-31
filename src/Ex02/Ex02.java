package Ex02;

import java.util.Scanner;

public class Ex02 {

	public static void main(String[] args) {
		
		Scanner receba = new Scanner(System.in);
        char option;
        double preco = 0;
        int quantidade;

        System.out.println("Menu Lanchonete");
        System.out.println("a- Café (R$15) ");
        System.out.println("b- Suco (R$6) ");
        System.out.println("c- Refrigerante (R$5)");
        System.out.println("ESCOLHA A OPÇAO ");
        option = receba.next().charAt(0);
        System.out.println("Digite a Quantidade");
        quantidade = receba.nextInt();

        switch (option) {
            case 'a':
                preco = 15 * quantidade;
                break;
            case 'b':
                preco = 6 * quantidade; 
                break;
            case 'c':
                preco = 5 * quantidade; 
                break;
            default:
                System.out.println("opção invalida");
        }
        if (quantidade >=3) {
        System.out.println("voce recebeu 10% de desconto por comprar 3 itens!");
        System.out.println("Total da compra: R$"+preco*0.90);
	    }else{
	    System.out.println("Total da compra: R$" + preco );
	    }
          receba.close();   

		}

	}
	
