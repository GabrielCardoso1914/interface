package Interface_atividade;

public class objetoveiculo {

	public static void main(String[] args) {
		ferrari objetoFerrari = new ferrari();
		lamborghini objetolamborghini = new lamborghini();
		objetoFerrari.ligar();
		objetoFerrari.desligar();
		objetoFerrari.manobrar();
		objetoFerrari.engatar();
		objetoFerrari.acelerar();
		objetoFerrari.frear();
		System.out.println(" ");
		objetolamborghini.ligar();
		objetolamborghini.desligar();
		objetolamborghini.manobrar();
		objetolamborghini.engatar();
		objetolamborghini.acelerar();
		objetolamborghini.frear();
	}

}
