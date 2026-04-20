package sistema_bancario;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Conta> contas = new ArrayList<>();

        System.out.println("Bem-vind@ ao Banco Buzz");
        
        int opcao = 0;

        while (opcao != 7) {
            System.out.println("\n1. Criar conta");
            System.out.println("2. Depositar");
            System.out.println("3. Sacar");
            System.out.println("4. Transferir");
            System.out.println("5. Listar contas");
            System.out.println("6. Calcular tributos");
            System.out.println("7. Sair");
            System.out.println("Digite o número da operação desejada: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    criarConta(sc, contas);
                    break;
                case 2:
                    depositar(sc, contas);
                    break;
                case 3:
                    sacar(sc, contas);
                    break;
                case 4:
                    transferir(sc, contas);
                    break;
                case 5:
                    listarContas(contas);
                    break;
                case 6:
                    calcularTributos(contas);
                    break;
                case 7:
                    System.out.println("Encerrando sistema.");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }

        }
        sc.close();
	}
	
	public static Conta buscarConta(ArrayList<Conta> contas, int numero) {
		for (Conta c : contas) {
			if (c.getNumero() == numero) {
				return c;
			}
		}
		return null;
	}
	
	public static void criarConta(Scanner sc, ArrayList<Conta> contas) {
		sc.nextLine();
		System.out.println("Nome do cliente: ");
		String nome = sc.nextLine();
		
		System.out.println("1 - Conta Corrente");
		System.out.println("2 - Conta Poupança");
		int tipo = sc.nextInt();
		
		Conta novaConta;
		
		if (tipo == 1) {
			novaConta = new ContaCorrente(nome);
		} else {
			novaConta = new ContaPoupanca(nome);
		}
		
		contas.add(novaConta);
		System.out.println("Conta criada. Número: " + novaConta.getNumero());
	}
	
	public static void depositar(Scanner sc, ArrayList<Conta> contas) {
		System.out.println("Número da conta: ");
		int numero = sc.nextInt();
		
		Conta conta = buscarConta(contas, numero);
		
		if (conta != null) {
			System.out.print("Valor: ");
			float valor = sc.nextFloat();
			conta.depositar(valor);
		} else {
			System.out.println("Conta não encontrada.");
		}
	}
	
	public static void sacar(Scanner sc, ArrayList<Conta> contas) {
		System.out.println("Número da conta: ");
		int numero = sc.nextInt();
		
		Conta conta = buscarConta(contas, numero);
		
		if (conta != null) {
			System.out.print("Valor: ");
			float valor = sc.nextFloat();
			conta.sacar(valor);
		} else {
			System.out.println("Conta não encontrada.");
		}
	}
	
	public static void transferir(Scanner sc, ArrayList<Conta> contas) {
		System.out.println("Conta origem: ");
		int origem = sc.nextInt();
		System.out.println("Conta destino: ");
		int destino = sc.nextInt();
		
		Conta contaOrigem = buscarConta(contas, origem);
		Conta contaDestino = buscarConta(contas, destino);
		
		if (contaOrigem != null && contaDestino != null) {
			System.out.print("Valor: ");
			float valor = sc.nextFloat();
			contaOrigem.transferir(contaDestino, valor);
		} else {
			System.out.println("Conta não encontrada.");
		}
	}
	
	public static void listarContas(ArrayList<Conta> contas) {
		if (contas.isEmpty()) {
			System.out.println("Nenhuma conta cadastrada.");
			}
		
		for (Conta c : contas) {
			String tipo;
			if (c instanceof ContaCorrente) {
				tipo = "Corrente";
			} else {
				tipo = "Poupança";
			}
			System.out.println(
					"Número: " + c.getNumero() + 
					" | Nome: " + c.getNome() + 
					" | Saldo: " + c.getSaldo() + 
					" | Tipo: " + tipo);
		}
	}
	
	public static void calcularTributos(ArrayList<Conta> contas) {
		float totalTributos = 0;
		for (Conta c : contas) {
			if (c instanceof ITributavel) {
				ITributavel t = (ITributavel) c;
				totalTributos += t.calcularTributos();
			}
		}
		System.out.println("Total de tributos: " + totalTributos);
	}
}
