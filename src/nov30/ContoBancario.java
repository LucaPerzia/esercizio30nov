package nov30;

public class ContoBancario {
	double saldo;
	double versamento;
	double prelievo;
	double aggiornamento1;
	double aggiornamento2;
	double interessi;
	
	public void mostra() {
		System.out.println("Saldo iniziale: " + saldo + " euro");
		System.out.println("Versamento: " + versamento + " euro");
		System.out.println("Saldo aggiornato: " + aggiornamento1 + " euro");
		System.out.println("Prelievo: " + prelievo + " euro");
		System.out.println("Saldo aggiornato: " + aggiornamento2 + " euro");
		System.out.println("Saldo con interesse del 3%: " + interessi + " euro");
	}
	
}
