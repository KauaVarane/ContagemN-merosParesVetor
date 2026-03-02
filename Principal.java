package View;

import Controller.VetController;

public class Principal 
{
	public static void main(String[] args) 
	{
		VetController vetController = new VetController();
		int vetor[] = { 2 , 5 , 8 , 7 , 10 , 3 } ;
		int tamanho = vetor.length ;
		int resultado = vetController.contarPares( vetor , tamanho );
		System.out.println( resultado );
	}
}