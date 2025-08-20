package Desafios2;

public class Fornecedor {

	int Id;
	String RazaoSocial;
	String Nomefantasia;
	String Cnpj;
	String Endereco;
	String Fone;
	String Email;
	String InscricaoEstadual;
	String Fornecer;
	String GerarLucro;
	String PerderLucro;
	public int getId() {
		return Id;
	}
	public void setId(int id) {
		Id = id;
	}
	public String getRazaoSocial() {
		return RazaoSocial;
	}
	public void setRazaoSocial(String razaoSocial) {
		RazaoSocial = razaoSocial;
	}
	public String getNomefantasia() {
		return Nomefantasia;
	}
	public void setNomefantasia(String nomefantasia) {
		Nomefantasia = nomefantasia;
	}
	public String getCnpj() {
		return Cnpj;
	}
	public void setCnpj(String cnpj) {
		Cnpj = cnpj;
	}
	public String getEndereco() {
		return Endereco;
	}
	public void setEndereco(String endereco) {
		Endereco = endereco;
	}
	public String getFone() {
		return Fone;
	}
	public void setFone(String fone) {
		Fone = fone;
	}
	public String getEmail() {
		return Email;
	}
	public void setEmail(String email) {
		Email = email;
	}
	public String getInscricaoEstadual() {
		return InscricaoEstadual;
	}
	public void setInscricaoEstadual(String inscricaoEstadual) {
		InscricaoEstadual = inscricaoEstadual;
	}
	public String getFornecer() {
		return Fornecer;
	}
	public void setFornecer(String fornecer) {
		Fornecer = fornecer;
	}
	public String getGerarLucro() {
		return GerarLucro;
	}
	public void setGerarLucro(String gerarLucro) {
		GerarLucro = gerarLucro;
	}
	public String getPerderLucro() {
		return PerderLucro;
	}
	public void setPerderLucro(String perderLucro) {
		PerderLucro = perderLucro;
	}
	
	public void DetalhesDoFornecedor () {
		System.out.println("O Id da conta é: " + Id);
		System.out.println("A Razao Social é: " + RazaoSocial);
		System.out.println("O nome Fantasia é: " + Nomefantasia);
		System.out.println("O Cnpj é: " + Cnpj);
		System.out.println("O endereco é: " + Endereco);
		System.out.println("O número de telefone é: " + Fone);
		System.out.println("O Email é: " + Email);
		System.out.println("A inscrição Estadual é: " + InscricaoEstadual);
			}
	
	public void Fornecer () {
		System.out.println("Fornecer");
	}
	
	public void GerarLucro () {
		System.out.println("Gerando Lucro");
	}
	
	public void PerderLucro () {
		System.out.println("Perdendo Lucro");
	}
	
}
