package Classes;

public class Teste {
	public static void main(String[] args) {
		/* CRIAÇÃO DE CLIENTE E CONTAS */
		Cliente c1 = new Cliente("Carlos", "655.105.760-81");
		ContaCorrente contaCorrente1 = new ContaCorrente(c1);
		ContaCorrente contaCorrente2 = new ContaCorrente(c1);
		c1.adicionarConta(contaCorrente1);
		c1.adicionarConta(contaCorrente2);
		c1.listarContas();
		System.out.println(c1);
		System.out.println();
		
		contaCorrente1.depositar(1000);
		contaCorrente1.transferir(contaCorrente2, 800);
		c1.listarContas();
		System.out.println(c1);
		System.out.println();
		
		Cliente c2 = new Cliente("Heitor", "802.914.360-56");
		ContaPoupanca contaPoupanca1 = new ContaPoupanca(c2);
		ContaPoupanca contaPoupanca2 = new ContaPoupanca(c2);
		c2.adicionarConta(contaPoupanca1);
		c2.adicionarConta(contaPoupanca2);
		
		c2.listarContas();
		System.out.println(c2);
		System.out.println();
		
		contaPoupanca2.depositar(1000);
		c2.listarContas();
		System.out.println(c2);
		System.out.println();
		
		contaPoupanca2.transferir(contaPoupanca1, 800);
		
		System.out.println("Taxa para transferir: R$ " + contaPoupanca2.calcularTributo(800));
		System.out.println();
		c2.listarContas();
		System.out.println(c2);
		System.out.println();
		
		contaPoupanca1.render(10);
		c2.listarContas();
		System.out.println(c2);
		System.out.println();
				
		Cliente c3 = new Cliente("Ana Karina", "186.655.140-07");
		ContaInvestimento contaInvestimento1 = new ContaInvestimento(c3);
		ContaInvestimento contaInvestimento2 = new ContaInvestimento(c3);
		c3.adicionarConta(contaInvestimento1);
		c3.adicionarConta(contaInvestimento2);
		
		c3.listarContas();
		System.out.println(c3);
		System.out.println();
		
		contaInvestimento1.depositar(1000);
		contaInvestimento1.Investir(400);
		c3.listarContas();
		System.out.println(c3);
		System.out.println();
		
		contaInvestimento1.render(10);
		c3.listarContas();
		System.out.println(c3);
		System.out.println();

		System.out.println("Taxa para transferir: R$ " + contaInvestimento1.calcularTributo(800));
		System.out.println();
		contaInvestimento1.transferir(contaInvestimento2, 800);
		c3.listarContas();
		System.out.println(c3);
	}
}
