/*
 *Construir uma função recursiva que receba um vetor e seu tamanho e apresente a quan�dade de
 *números pares existentes no vetor. Considere que a entrada deve ser, apenas de números naturais
 *diferentes de zero. 
 */
package Controller;

public class VetController 
{
	public VetController() 
	{
		super();
	}
	public int contarPares( int vetor[] , int tamanho ) 
	{
		//condição de parada
		if ( tamanho == 0 ) 
		{
			return 0 ;
		}
		else if ( vetor[tamanho - 1] % 2 == 0 ) 
			{
				return 1 + contarPares( vetor , tamanho - 1 ); //chamada da função
			}
			else 
			{
				return contarPares( vetor , tamanho - 1 ); //chamada da função
			}
	}
}