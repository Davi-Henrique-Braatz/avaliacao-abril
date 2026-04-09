import java.util.Scanner;

public class questao2Avaliacao {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 
		Scanner input = new Scanner(System.in);
	
		// Criar as variáveis.
		
	String nome;
	double vendas;
	char continuar = 's';
	
		
		// Usar laço de repetição para entrar com os dados de vários vendedores, precisa conter- Nome do vendedor e total de vendas do mês em reais
	
	while(continuar == 's') {
		
		System.out.println("Insira o nome do vendedor: ");
		nome = input.nextLine();
			
				
			System.out.println("Insira o total de vendas em R$ que o funcionário realizou");
			vendas = input.nextDouble();
			
			double salario = vendas * 0.17;
			
			
			
			
			
			System.out.println("Nome: " + nome);
			
			System.out.println("Total de vendas: R$"+vendas);
			
			System.out.println("A comissão de vendas será: RS$"+salario);
			
			System.out.println("Deseja continuar? ");
			continuar = input.next().charAt(0);
			
			

			
		}
		
			
		
		
	
	
	
	
		
		
		
		
	
	
	
	
	
	
	
	
	
	
	
	
	}


	
}
