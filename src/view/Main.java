package view;
import controller.Controller;
public class Main {
	public static void main(String args[]) {
		Controller c = new Controller();
		String texto = "JGRBHLW";
		String[] carac = texto.split("");
	   
		c.Pilha(carac, carac.length);
		
	}
}
