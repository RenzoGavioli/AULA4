package Desafios2;

public class ObjetoCadeira {
public static void main(String[] args) {
	
	Cadeira cadeira1 = new Cadeira();
	
	cadeira1.setCor("Preto");
	cadeira1.setMaterial("Couro e ferro");
	cadeira1.setNumPernas("5");
	cadeira1.setNumRodas("5");
	
	cadeira1.DetalhesDaCadeira();
}
}
