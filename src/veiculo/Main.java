package veiculo;

public class Main {

	public static void main(String[] args) {
		TrasporteFacctory factory;

		factory = new Motof();
		Trasporte t=factory.criarTransporte();
		t.Entregar();
	}

}
