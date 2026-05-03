package Classes;

public abstract class Conta implements Transacao{	
	 private static int contador = 1;
	 private String numero;
	 private Cliente titular;
	 protected double saldo;
	 
	 public Conta(Cliente titular) {
		this.numero = String.format("%08d", contador++);
		this.titular = titular;
	 }
	 
	 public abstract boolean sacar(double valor);
	 public abstract boolean transferir(Conta destino, double valor);

	 public void depositar(double valor) {
		 saldo += valor;
	 };
	 
	 public String getNumero() {
		 return numero;
	 }
	 public Cliente getTitular() {
		 return titular;
	 }
	 public void setTitular(Cliente titular) {
		 this.titular = titular;
	 }
	 public double getSaldo() {
		 return saldo;
	 }
	 public void setSaldo(double saldo) {
		 this.saldo = saldo;
	 }
	 public void exibirSaldo() {
		 System.out.printf("Conta %d | Titular: %s | Saldo: R$ %.2f%n",numero, titular.getNome(), saldo);
	    }
	 @Override
	 public String toString() {
	        return "Conta nº " + numero +
	                " | Titular: " + (titular != null ? titular.getNome() : "Sem titular") +" | Saldo: R$ " + String.format("%.2f", saldo);
	    }
	 
}
