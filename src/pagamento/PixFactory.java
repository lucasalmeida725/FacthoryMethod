package pagamento;

public class PixFactory extends PagamentoF {
	@Override
	Pagamento Criar() {
		return new Pix();
	}
}
