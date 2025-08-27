package Interface_atividade;

import Interface.animal01;

public class ferrari implements veiculo{

	@Override
	public void ligar() {
		System.out.println("Ligando a Ferrari");
	}

	@Override
	public void desligar() {
		System.out.println("Desligando a Ferrari");
	}

	@Override
	public void manobrar() {
		System.out.println("Manobrando a Ferrari");
	}

	@Override
	public void engatar() {
		System.out.println("Engatando a Ferrari");
	}
	@Override
	public void acelerar() {
		System.out.println("Acelerando a Ferrari");
	}
	@Override
	public void frear() {
		System.out.println("Freando a Ferrari");	
	}
}
