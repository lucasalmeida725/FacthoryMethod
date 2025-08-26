package pagamento;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		PagamentoF f;

		System.out.println("Qual metodo de pagamento");
		String metodo = sc.nextLine().toLowerCase();

		if (metodo.equalsIgnoreCase("Pix")) {
			f = new PixFactory();
		} else if (metodo.equalsIgnoreCase("Cartao")) {
			f = new CartaoF();
		} else {
			System.out.println("Opcao invalida");
			return;
		}
		Pagamento p = f.Criar();
		p.Procesar(1500);

	}

}
