package Desafios2;

public class Conta {

	int Id;
	String tipo;
	double saldo;
	
	public int getId() {
		return Id;
	}
	public void setId(int id) {
		Id = id;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public double getSaldo() {
		return saldo;
	}
	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	
	public void DetalhesDaConta () {
		System.out.println("O Id da conta é: " + Id);
		System.out.println("O tipo da conta é: " + tipo);
		System.out.println("O saldo disponível é: " + saldo + " R$");
			}
	
	public void Sacar () {
		System.out.println("Sacando");
	}
	
	public void Depositar () {
		System.out.println("Depositando");
	}
	
}
