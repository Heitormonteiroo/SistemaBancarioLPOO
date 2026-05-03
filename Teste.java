package Classes;

public class ContaInvestimento extends Conta implements Tributavel{
	
	private double ValorInvestido;
	private double taxa = 0.01; //1% do valorTotal
	private double rendimento = 0.012; // 1,2% a.m.
	
	public ContaInvestimento(Cliente titular) {
		super(titular);
		ValorInvestido = 0;
	};
	
	boolean Investir(double valor) {
		if(saldo > valor) {			
			ValorInvestido += valor;
			saldo -= valor;
			return true;
		}
		return false;
	}
	
	public void depositar(double valor) {
		saldo += valor;
	};
	
	public boolean sacar(double valor) {
		double taxaVariavel = calcularTributo(valor);
		if (saldo >= valor) {			
			saldo -= valor;
			return true;
		} else if (saldo + ValorInvestido >= valor + taxaVariavel) {
			ValorInvestido -= (valor - saldo + taxaVariavel);
			saldo = 0;
			return true;
		} 
		return false;
	};
	
	public boolean transferir(Conta destino, double valor) {
		double taxaVariavel = calcularTributo(valor);
		if (saldo >= valor) {
			destino.saldo += valor;
			saldo -= valor;			
			return true;
		} else if (saldo + ValorInvestido >= valor + taxaVariavel) {
			destino.saldo += valor;
			ValorInvestido -= (valor - saldo + taxaVariavel);
			saldo = 0;			
			return true;
		};
		return false;
	};
	
	void render(int meses) {
		ValorInvestido += ValorInvestido*(rendimento * meses);
	}

	@Override
	public String toString() {
		return "Conta nº " + getNumero() +
	                " | Titular: " + (getTitular() != null ? getTitular().getNome() : "Sem titular") +" | Saldo: R$ " + String.format("%.2f", saldo) +" | Valor Investido: R$ " + String.format("%.2f", ValorInvestido);
	}
	
	public double calcularTributo(double valorOperacao) {
		if(valorOperacao > saldo) {			
			double taxaVariavel = valorOperacao - saldo;
			taxaVariavel *= taxa;
			return taxaVariavel;
		}
		return 0;
	};
}
