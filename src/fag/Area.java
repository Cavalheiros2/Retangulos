package fag;

import java.util.Scanner;

import fag.objetos.Retangulo;

public class Area {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		Retangulo retanguloum = new Retangulo();
		
		System.out.println("Digite a largura do retangulo");
		retanguloum.setLargura(ler.nextDouble());
		System.out.println("Digite a altura do retangulo");
		retanguloum.setAltura(ler.nextDouble());
		
		System.out.printf("A area do retangulo e: %.2f\n",retanguloum.area());
		System.out.printf("O perimetro do retangulo e: %.2f\n",retanguloum.perimeto());
	}

}
