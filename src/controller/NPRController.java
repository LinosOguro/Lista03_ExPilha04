package controller;

import br.elinos.pilhaInt.PilhaInt;

public class NPRController {
	PilhaInt p = new PilhaInt();

	public void insereValor(int valor) {
		p.Push(valor);
	}

	public int npr(String op) throws Exception {
		if (!op.equals("+") && !op.equals("-") && !op.equals("*") && !op.equals("/")) {
			throw new Exception("Operador inválido");
		}

		if (p.Size() < 2) {
			throw new Exception("Pilha com valores insuficientes");
		}

		int v2 = p.Pop();
		int v1 = p.Pop();

		int resultado = 0;

		switch (op) {
		case "+":
			resultado = v1 + v2;
			break;
		case "-":
			resultado = v1 - v2;
			break;
		case "*":
			resultado = v1 * v2;
			break;
		case "/":
			resultado = v1 / v2;
			break;
		}
		p.Push(resultado);
		return resultado;
	}
	
	public boolean pilhaVazia() {
		return p.isEmpty();
	}
	
	public int topo() throws Exception {
		return p.Top();
	}
}
