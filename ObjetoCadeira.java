package Interface_atividade;

public class ObjetoCadeira {

	public static void main(String[] args) {
		CadeiraAzul cadeiraAzul = new CadeiraAzul();
		CadeiraAzul cadeiraVermelha = new CadeiraAzul();

		cadeiraAzul.empurrar();
		cadeiraAzul.girar();
		cadeiraAzul.levantar();
		cadeiraAzul.sentar();
		System.out.println(" ");
		cadeiraVermelha.empurrar();
		cadeiraVermelha.girar();
		cadeiraVermelha.levantar();
		cadeiraVermelha.sentar();
	}

}
