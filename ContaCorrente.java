package Classes;

import java.util.ArrayList;

public class Cliente implements Comparable<Cliente>{
	
	 private String nome;
	 private String cpf;
	 private String telefone;
	 private String email;
	 private ArrayList<Conta> contas;
	 public Cliente(String nome, String cpf) {
	        this.nome = nome;
	        this.cpf = cpf;
	        this.contas = new ArrayList<>();
	  }
	 public String getNome() {
		return nome;
	}
	 public void setNome(String nome) {
		 this.nome = nome;
	 }
	 public String getCpf() {
		 return cpf;
	 }
	 public void setCpf(String cpf) {
		 this.cpf = cpf;
	 }
	 public String getTelefone() {
		 return telefone;
	 }
	 public void setTelefone(String telefone) {
		 this.telefone = telefone;
	 }
	 public String getEmail() {
		 return email;
	 }
	 public void setEmail(String email) {
		 this.email = email;
	 }
	 public ArrayList<Conta> getContas() {
		 return contas;
	 }
	 public void setContas(ArrayList<Conta> contas) {
		 this.contas = contas;
	 }
	 @Override
	 public int compareTo(Cliente outro) {
	        if (outro == null) return 1;
	        return this.nome.compareToIgnoreCase(outro.nome);
	    }
	 public void adicionarConta(Conta conta) {
		 if (conta != null && !contas.contains(conta)) {
	            contas.add(conta);
	        }
	 }
	 public void removerConta(Conta conta) {
	        contas.remove(conta);
	    }

	 public void listarContas() {
		 for (Conta c : contas) {
			 System.out.println(c);
		 }
	 }
	 @Override
	 public String toString() {
	        return nome + " (CPF: " + cpf + ")";
	    }
	 
}
