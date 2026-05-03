package Classes;

public class ContaCorrente extends Conta {
	
	public ContaCorrente(Cliente titular) {
		super(titular);
	};
	
	public boolean sacar(double valor) {
		if (saldo >= valor) {
			saldo -= valor;
			return true;
		};
		return false;
	};
	
	public boolean transferir(Conta destino, double valor) {
		if (saldo >= valor) {
			saldo -= valor;
			destino.saldo += valor;
			return true;
		};
		return false;
	};
};