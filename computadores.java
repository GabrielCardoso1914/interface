package Interface_atividade;

public class computadores implements computador {
	@Override
	public void ligar() {
		System.out.println("Ligando o computador");
	}

	@Override
	public void desligar() {
		System.out.println("Desligando o computador");
	}

	@Override
	public void reiniciar() {
		System.out.println("Reiniciando o computador");
	}

	@Override
	public void carregandoSistema() {
		System.out.println("Carregando o sistema do computador");
	}
}
