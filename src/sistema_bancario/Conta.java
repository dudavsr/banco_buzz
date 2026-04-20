package sistema_bancario;

public abstract class Conta {
	private static int proximoNumero = 101;
	
	private int numero;
	private String nome;
	private float saldo;
	
	public Conta(String nome) {
		this.numero = proximoNumero++;
		this.nome = nome;
		this.saldo = 0;
	}
	
	public int getNumero() {
		return numero;
	}
	public String getNome() {
		return nome;
	}
	public float getSaldo() {
		return saldo;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public void setSaldo(float saldo) {
		this.saldo = saldo;
	}
	
	public void depositar(float valor) {
		saldo += valor;
		System.out.println("Depósito realizado com sucesso.");
	}
	public abstract void sacar(float valor);
	public abstract void transferir(Conta destino, float valor);
}
