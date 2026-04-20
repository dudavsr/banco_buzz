package sistema_bancario;

public class ContaPoupanca extends Conta {
	public ContaPoupanca(String nome) {
		super(nome);
	}
	
	@Override
	public void sacar(float valor) {
		if (getSaldo() >= valor) {
			setSaldo(getSaldo() - valor);
			System.out.println("Saque realizado com sucesso.");
		} else {
			System.out.println("Saldo insuficiente.");
		}
	}
	
	@Override
	public void transferir(Conta destino, float valor) {
		if (getSaldo() >= valor) {
			setSaldo(getSaldo() - valor);
			destino.depositar(valor);
			System.out.println("Transferência realizada com sucesso.");
		} else {
			System.out.println("Saldo insuficiente.");
		}
	}
}
