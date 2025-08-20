package Desafios2;

public class Cadeira {
String Cor;
String Material;
String NumRodas;
String NumPernas;
String Girar;
String Abaixar;
String Levantar;
String Andar;

public String getCor() {
	return Cor;
}
public void setCor(String cor) {
	Cor = cor;
}
public String getMaterial() {
	return Material;
}
public void setMaterial(String material) {
	Material = material;
}
public String getNumRodas() {
	return NumRodas;
}
public void setNumRodas(String numRodas) {
	NumRodas = numRodas;
}
public String getNumPernas() {
	return NumPernas;
}
public void setNumPernas(String numPernas) {
	NumPernas = numPernas;
}
public String getGirar() {
	return Girar;
}
public void setGirar(String girar) {
	Girar = girar;
}
public String getAbaixar() {
	return Abaixar;
}
public void setAbaixar(String abaixar) {
	Abaixar = abaixar;
}
public String getLevantar() {
	return Levantar;
}
public void setLevantar(String levantar) {
	Levantar = levantar;
}
public String getAndar() {
	return Andar;
}
public void setAndar(String andar) {
	Andar = andar;
	
	}

public void DetalhesDaCadeira () {
	System.out.println("A cor da Cadeira é: " + Cor);
	System.out.println("O número de rodas é: " + NumRodas);
	System.out.println("O material ultilizado é: " + Material);
	System.out.println("O número de pernas da cadeira é: " + NumRodas);
		}

  public void Girar () {
	  System.out.println("Girarando");	
}
  
  public void Abaixar () {
	  System.out.println("Abaixando"); 
  }
  
  public void Levantar () {
	  System.out.println("Levantando"); 
  }
  
  public void Andar () {
	  System.out.println("Andando"); 
  }


	
	
	
}


