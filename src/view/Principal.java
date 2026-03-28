package view;

import java.util.Scanner;
import controller.NPRController;

public class Principal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		NPRController nprc = new NPRController();

		String entrada = "";

		while (!entrada.equalsIgnoreCase("sair")) {
			System.out.println("==============================\n"
					+ "Calculadora NPR\n"
					+ "------------------------------\n" 
					+ "Soma = +\n" 
					+ "Subtração = -\n" 
					+ "Multiplicação = *\n"
					+ "Divisão = /\n" 
					+ "Digite sair para finalizar\n"
					+ "==============================");
			entrada = sc.next();

			try {
				if (entrada.matches("-?\\d+")) {
					nprc.insereValor(Integer.parseInt(entrada));
				} else {
					int resultado = nprc.npr(entrada);
					System.out.println("Resultado: " + resultado);
				}
			} catch (Exception e) {
				System.out.println(e.getMessage());
			}
		}
		
		sc.close();
	}
}
