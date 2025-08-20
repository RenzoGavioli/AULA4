package Desafios2;

public class Pc {
	
String Cor;
String FormatoGabinete;
String Portabilidade;
String LigarPc;
String LigarMonitor;
String DesligarMonitor;
String DesligarPc;
String Funcionar;
public String getCor() {
	return Cor;
}
public void setCor(String cor) {
	Cor = cor;
}
public String getFormatoGabinete() {
	return FormatoGabinete;
}
public void setFormatoGabinete(String formatoGabinete) {
	FormatoGabinete = formatoGabinete;
}
public String getPortabilidade() {
	return Portabilidade;
}
public void setPortabilidade(String portabilidade) {
	Portabilidade = portabilidade;
}
public String getLigarPc() {
	return LigarPc;
}
public void setLigarPc(String ligarPc) {
	LigarPc = ligarPc;
}
public String getLigarMonitor() {
	return LigarMonitor;
}
public void setLigarMonitor(String ligarMonitor) {
	LigarMonitor = ligarMonitor;
}
public String getDesligarMonitor() {
	return DesligarMonitor;
}
public void setDesligarMonitor(String desligarMonitor) {
	DesligarMonitor = desligarMonitor;
}
public String getDesligarPc() {
	return DesligarPc;
}
public void setDesligarPc(String desligarPc) {
	DesligarPc = desligarPc;
}
public String getFuncionar() {
	return Funcionar;
}
public void setFuncionar(String funcionar) {
	Funcionar = funcionar;
}

public void DetalhesPc () {
	System.out.println("A cor do Pc é:" + Cor);
	System.out.println("O formato do gabinete é:" + FormatoGabinete);
	System.out.println("A potabilidade do Pc é:" + Portabilidade);
}

public void LigarPc () {
	System.out.println(" Ligando o Pc");
}

public void LigarMonitor () {
	System.out.println(" Ligando o Monitor");
}

public void DesligarMonitor () {
	System.out.println(" Desligando o Monitor");
}

public void DesligarPc () {
	System.out.println("Desligando o Pc");
	}
		
public void DesligarFuncionar () {
		System.out.println(" Em funcionamento");
}

}
