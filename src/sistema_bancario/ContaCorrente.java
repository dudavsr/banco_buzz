package sistema_bancario;

public class ContaCorrente extends Conta implements ITributavel{
	public ContaCorrente(String nome) {
		super(nome);
	} 
	
	@Override
	public void sacar(float valor) {
		float total = valor * 1.05f;
		if (getSaldo() >= total) {
			setSaldo(getSaldo() - total);
			System.out.println("Saque realizado com sucesso.");
		} else {
			System.out.println("Saldo insuficiente.");
		}
	}
	
	@Override
	public void transferir(Conta destino, float valor) {
		float total = valor * 1.05f;
		if (getSaldo() >= total) {
			setSaldo(getSaldo() - total);
			destino.depositar(valor);
			System.out.println("Transferência realizada com sucesso.");
		} else {
			System.out.println("Saldo insuficiente.");
		}
	}
	
	@Override
	public float calcularTributos() {
		return getSaldo() * 0.01f;
	}
}
