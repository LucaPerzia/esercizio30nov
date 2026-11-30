package nov30;

public class ContoBancarioTest {

	public static void main(String[] args) {
		 ContoBancario mioSaldo = new ContoBancario();
		 mioSaldo.saldo = 1000.00;
		 mioSaldo.versamento= 500.00;
		 mioSaldo.prelievo = 200.00;
		 mioSaldo.aggiornamento1= mioSaldo.saldo + mioSaldo.versamento;
		 mioSaldo.aggiornamento2= mioSaldo.aggiornamento1 - mioSaldo.prelievo;
		 mioSaldo.interessi= mioSaldo.aggiornamento2 * 3 / 100 + mioSaldo.aggiornamento2;
		 
		 mioSaldo.mostra();
		 
	}
	
}
