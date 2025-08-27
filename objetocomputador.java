package Interface_atividade;

public class objetocomputador {

	public static void main(String[] args) {
		computadores objetoGamer = new computadores();
		computadores objetoHome = new computadores();
		objetoGamer.ligar();
		objetoGamer.desligar();
		objetoGamer.reiniciar();
		objetoGamer.carregandoSistema();
		System.out.println(" ");
		objetoHome.ligar();
		objetoHome.desligar();
		objetoHome.reiniciar();
		objetoHome.carregandoSistema();
	}

}
