package fag.objetos;

public class Retangulo {
	private double largura;
	private double altura;
	
	public Retangulo() {
		
	}
	public Retangulo(double largura, double altura) {
		setAltura(altura);
		setLargura(largura);
	}
	
	public double getLargura() {
		return largura;
	}
	public void setLargura(double largura) {
		if(largura>0) {
			this.largura = largura;
		}
	}
	
	public double getAltura() {
		return altura;
	}
	public void setAltura(double altura) {
		if(altura>0) {
			this.altura = altura;
		}
	}
	
	public double area() {
		return altura*largura;
	}
	
	public double perimeto() {
		return 2*(altura+largura);
	}
}
