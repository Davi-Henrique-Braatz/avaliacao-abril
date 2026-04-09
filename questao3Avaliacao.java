import java.util.Scanner;

public class questao3Avaliacao {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Scanner input = new Scanner(System.in);

int vetor[] = {6, 3, 1, 7, 4, 2, 3, 8, 4, 1};

int inicio = -1;
int fim = -1;

while( true) {
	
	System.out.println("Digite o índice inicial( 0 a "+ (vetor.length - 1) + "): ");
	
	inicio = input.nextInt();
	
System.out.println("Digite o índice final( 0 a "+ (vetor.length - 1) + "): ");
	
	fim = input.nextInt();
	
	if(inicio >= 0 && fim >= 0 && inicio < vetor.length && fim < vetor.length && inicio <= fim) {
		
		break;
		
		
	}else {
		
		System.out.println("Índice Inválido");	
		
	}
	
}
	
	int tamanho = fim - inicio + 1;
	
	int vetor2[] = new int[tamanho];
	
	int j = 0;
	for(int i = 0; i <= fim; i++) {
		
		vetor2[j] = vetor[i];
		j++;
		
		
	}
	
	System.out.println("O novo vetor é: ");
	
	for (int i = 0; i < vetor2.length; i++) {
		
		System.out.println(vetor2[j] + " ");
		
		
	}
	
	
	
	
	
	}

}
