package controller;

import pilhastring.PilhaString;

public class Controller {

	public Controller() {
		super();
	}

	public void Pilha(String[] vetor, int tam) {
		PilhaString p = new PilhaString();
		for (int i = 0; i < tam; i++) {

			p.push(vetor[i]);
		}
		try {
			String W = p.pop();
			p.pop();
			p.pop();
			p.pop();
			String R = p.pop();
			System.out.print(R  + " " + " " + W);
		} catch (Exception e) {
			e.printStackTrace();
		}

		try {p.pop();p.pop();}catch(Exception e) {e.printStackTrace();}
		p.push("L");
		p.push("B");
		p.push("M");
		p.push("G");
		p.push("K");


		
	}
}
