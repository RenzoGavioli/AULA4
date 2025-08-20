package Desafios2;

public class ObjetoFornecedor {
public static void main(String[] args) {
	
	Fornecedor fornecedor1 = new Fornecedor();
	
	fornecedor1.setId(732672163);
	fornecedor1.setRazaoSocial("SENAI");
	fornecedor1.setNomefantasia("SENAI");
	fornecedor1.setCnpj("03.774.819/0001-02");
	fornecedor1.setEndereco("Avenida Paulista, 1313");
	fornecedor1.setFone("0800 55 1000");
	fornecedor1.setEmail("empresasenai.com.br");
	fornecedor1.setInscricaoEstadual("2453845678");
	
	fornecedor1.DetalhesDoFornecedor();
}
}