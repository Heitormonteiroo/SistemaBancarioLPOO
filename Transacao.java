package Classes;

public class ContaPoupanca extends Conta implements Tributavel{
	private double taxa = 2.5; //R$ 2,50
	private double limiteChequeEspecial = 500; //R$ 500,00
	private double rendimento = 0.001; // 0,01% a.m.
	
	public ContaPoupanca(Cliente titular) {
		super(titular);
	};
	
	public boolean sacar(double valor) {
		if (saldo + limiteChequeEspecial >= valor + taxa) {
			saldo -= (valor + taxa);
			return true;
		};
		return false;
	};
	
	public boolean transferir(Conta destino, double valor) {
		if (saldo + limiteChequeEspecial >= valor + taxa) {
			saldo -= (valor + taxa);
			destino.saldo += valor;
			return true;
		};
		return false;
	};
	
	void render (int meses) {
		saldo += saldo * (rendimento * meses);
	};
	
	public double calcularTributo(double valorOperacao) {
		return taxa;
	};
};
