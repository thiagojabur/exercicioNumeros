package exercicio3103;

public class Principal {

	public static void main(String[] args) {
		int var1, var2, var3, var4, maior, menor;
		var1 = 1;
		var2 = 1;
		var3 = 3;
		var4 = 10;
		
		//Descubra o maior e mostre na tela.
		maior = var2;
		if (var1 > var2) 
			maior = var1;
		if (var3 > maior) 
			maior = var3;
		if (var4> maior) 
			maior = var4;
		
		System.out.println("O maior é: " + maior);
		menor = var2;
		if (var1 < var2) 
			menor = var1;
		if (var3 < menor) 
			menor = var3;
		if (var4 < menor) 
			menor = var4;
		System.out.println("O menor é: " + menor);

		System.out.println("A soma é: " + (var1+var2+var3+var4) );
		
		System.out.println("A média é: " + ((var1+var2+var3+var4)/4.0) );

		String nome = "Thiago";
		System.out.println(nome.toUpperCase());
		
		for (int i = 30; i<=50; i+=2) 
			System.out.print(i + " ");
	}

}
