package elseif;

import java.util.Scanner;

public class desafio01 {
	
	public static void main(String[] args) {
		
		//ENTRADA
		
	double n1, n2, n3, n4; 
	double media; 
	
	Scanner ler = new Scanner(System.in);
	
	System.out.println("Insira a primeira nota: ");
	n1 = ler.nextDouble();
	
	System.out.println("Insira a segunda nota: ");
	n2 = ler.nextDouble();
	
	System.out.println("Insira a terceira nota: ");
	n3 = ler.nextDouble();
	
	System.out.println("Insira a quarta nota: ");
	n4 = ler.nextDouble();
	
	ler.close();
	
	//PROCESSAMENTO
	
	media = (n1 + n2+ n3+ n4) / 4; 
	
	// SAÍDA
	
	if (media >= 6) {
	
		System.out.println("Sua média foi de: " + media + " Aprovado!");
		
	}else {
		System.out.println("Sua média foi de: " + media + " Reprovado!");
	}
	
	
	}

}
