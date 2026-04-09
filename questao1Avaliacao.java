import java.util.Scanner;

public class questao1Avaliacao {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	Scanner input = new Scanner(System.in);
		
		// Usuario entre com a informação dos dados do triângulo
		
	
	System.out.println("Qual a medida do lado A do triângulo: ");
	double tamanhoA = input.nextDouble();
	
	System.out.println("Qual a medida do lado B do triângulo: ");
	double tamanhoB = input.nextDouble();
	
	System.out.println("Qual a medida do lado C do triângulo: ");
	double tamanhoC = input.nextDouble();
			
		
			
		// Se eles são diferentes ou iguais um dos outros/ Equilátero, Isosceles ou Escaleno
		
		if(tamanhoA == tamanhoB && tamanhoB == tamanhoC) {
			System.out.println("Este triângulo é Equilátero");
			
			}else if(tamanhoA == tamanhoB || tamanhoA == tamanhoC || tamanhoB == tamanhoC) {
				
				System.out.println("Este triângulo é Isosceles");
				
			}else {
				
				System.out.println("Este triângulo é Escaleno");
				
			}
				
				
				
			
		
		
		
		
		
		
		
		
	
	
	
	
	
	
	
	
	}

}
