package aula10;

public class ObjetoComputador {
	public static void main(String[] args) {
		
		Gamer comp1 = new Gamer();
		Home comp2 = new Home();
		
		System.out.println("Computador Gamer: ");
		comp1.desligar();
		comp1.reiniciar();
		comp1.ligar();
		comp1.carregandoSistema();

		System.out.println();
		
		System.out.println("Computador Home:");

		comp2.desligar();
		comp2.reiniciar();
		comp2.ligar();
		comp2.carregandoSistema();
		
	}

}
