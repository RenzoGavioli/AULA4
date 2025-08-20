package Desafios2;

public class Usuario {

	int Id;
	String Nome;
	int Senha;
	String Permissao;
	String Usuario;
	String Sair;
	String Cadastrar;
	String Entrar;
	String RecuperarSenha;
	
	public int getId() {
		return Id;
	}
	public void setId(int id) {
		Id = id;
	}
	public String getNome() {
		return Nome;
	}
	public void setNome(String nome) {
		Nome = nome;
	}
	public int getSenha() {
		return Senha;
	}
	public void setSenha(int senha) {
		Senha = senha;
	}
	public String getPermissao() {
		return Permissao;
	}
	public void setPermissao(String permissao) {
		Permissao = permissao;
	}
	public String getUsuario() {
		return Usuario;
	}
	public void setUsuario(String usuario) {
		Usuario = usuario;
	}
	
	public void DetalhesUsuario () {
		System.out.println("Id do usúario é: " + Id);
		System.out.println("O nome do usúario é: " + Nome);
		System.out.println("A senha do  usúario é: " + Senha);
		System.out.println("A permissão do usúario é: " + Permissao);
		System.out.println("O tipo de usúario é: " + Usuario);
	}
	
	public void Sair () {
		System.out.println("Saindo");
	}
	
	public void Cadastrar () {
		System.out.println("Cadastrando");
	}
	
	public void Entrar() {
		System.out.println("Entrando");
	}
	
	public void RecuperarSenha () {
		System.out.println("Recuperando a senha");
	}
	
}
