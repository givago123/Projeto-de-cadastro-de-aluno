package application;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

import entities.RegistroAcademico;

public class Program {

	public static void main(String[] args) {
		
		final SimpleDateFormat sft = new SimpleDateFormat("dd/MM");
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		try {
		
			System.out.println("Começe sua matricula abaixo: ");
			System.out.print("Digite o nome do Aluno: ");
			String nome = sc.nextLine();
			System.out.print("Digite a matricula: ");
			int matricula = sc.nextInt();
			System.out.print("Digite a data da matricula: ");
			Date data = sft.parse(sc.next());
			System.out.print("Ano da matricula: ");
			int ano = sc.nextInt();
			
			System.out.println();
			System.out.print("Digite se o aluno é bolsista (s/n): ");
			char resposta = sc.next().charAt(0);
			
			if (resposta == 's') {
				System.out.println();
				System.out.print("Digite o valor da mensalidade: ");
				double mensalidade = sc.nextDouble();
				
	
				RegistroAcademico registro = new RegistroAcademico(nome, matricula, data, ano, mensalidade);
				
				System.out.println();
				System.out.println(registro.toString() + String.format("%.2f", registro.calculoMensalidade()));
			}
			else {
				System.out.println();
				System.out.print("Digite o valor da mensalidade: ");
				double mensalidade = sc.nextDouble();
	
				RegistroAcademico registro = new RegistroAcademico(nome, matricula, data, ano);
				
				System.out.println();
				System.out.println(registro.toString() + String.format("%.2f", mensalidade));
			}
		
		}
		catch (InputMismatchException e) {
			System.out.println("Digite um numero valido...");
		}
		catch (ParseException e) {
			System.out.println("Digite uma data valida...");
		}
		
		sc.close();
	}

}
