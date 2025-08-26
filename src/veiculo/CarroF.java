package veiculo;

public class CarroF extends TrasporteFacctory {
	
	Trasporte criarTransporte() {
		return new Carro();
	}
}
