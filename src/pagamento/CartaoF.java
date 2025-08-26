package pagamento;

public class CartaoF extends PagamentoF {
	Pagamento Criar() {
		return new Cartao();
	}
}
