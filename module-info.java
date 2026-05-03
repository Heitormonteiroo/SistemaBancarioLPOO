package Classes;

public interface Transacao {
	void depositar(double valor);
    boolean sacar(double valor);
    boolean transferir(Conta contaDestino, double valor);

}
