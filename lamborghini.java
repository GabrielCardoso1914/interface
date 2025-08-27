package Interface_atividade;

public class lamborghini implements veiculo {

	@Override
	public void ligar() {
		System.out.println("Ligando a Lamborghini");
	}

	@Override
	public void desligar() {
		System.out.println("Desligando a Lamborghini");
	}

	@Override
	public void manobrar() {
		System.out.println("Manobrando a Lamborghini");
	}

	@Override
	public void engatar() {
		System.out.println("Engatando a Lamborghini");
	}

	@Override
	public void acelerar() {
		System.out.println("Acelerando a Lamborghini");
	}

	@Override
	public void frear() {
		System.out.println("Freando a Lamborghini");
	}
}
