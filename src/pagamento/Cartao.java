package pagamento;

public class Cartao implements Pagamento {
	public void Procesar(double valor) {
		System.out.println("Pagamento no cartao de credito" + valor);
	}
}
