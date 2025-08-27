package Interface_atividade;

public class CadeiraAzul implements cadeiras {
	@Override
	public void empurrar() {
		System.out.println("Empurrando a cadeira");
	}

	@Override
	public void girar() {
		System.out.println("Girando a cadeira");
	}

	@Override
	public void levantar() {
		System.out.println("Levantando a cadeira");
	}

	@Override
	public void sentar() {
		System.out.println("Sentando na cadeira");
	}
}
