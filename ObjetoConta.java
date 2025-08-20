package Desafios2;

public class ObjetoConta {
public static void main(String[] args) {
	
	Conta conta1 = new Conta();
	
	conta1.setId(3245678);
	conta1.setSaldo(10);
	conta1.setTipo("Empresa");
	
	conta1.DetalhesDaConta();
}
}
