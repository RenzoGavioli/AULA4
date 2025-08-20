package Desafios2;

public class ObjetoUsuario {
public static void main(String[] args) {
	
	Usuario usuario1 = new Usuario();
	
	usuario1.setId(978327627);
	usuario1.setNome("Joaquim de Almeida Dias");
	usuario1.setSenha(123456);
	usuario1.setPermissao("ADM");
	usuario1.setUsuario("Admin");
	
   usuario1.DetalhesUsuario();
   
}
}
