package pagamento;

public class Pix implements Pagamento {
	public void Procesar(double valor) {
		System.out.println("Valor processado no pix :" + valor);
	}
}
