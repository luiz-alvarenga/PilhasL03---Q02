package view;

import model.Pilha;

public class Principal {
	
	public static void main (String[] args) {
		Pilha p = new Pilha();
		Pilha p2 = new Pilha();
		
		String[] vet = {"J", "G", "R", "B", "H", "L", "W"};
		
		for (int i = 0; i < vet.length; i ++) {
			p.push(vet[i]);
		}
		
		try {
		String w = p.pop(); //Faz o pop de "W" e guarda seu valor
		
		String aux = p.pop(); //Armazena os valores que serão inseridos na segunda pilha
		p2.push(aux);
		
		p.pop();
		
		aux = p.pop(); //Faz o pop de "L" e coloca na segunda pilha
		p2.push(aux);
		p2.push(w);
		
		aux = p.pop();	//Faz o pop de "H"
		System.out.println(aux+ " " +w);
		
		aux = p.pop(); //Faz o pop de "B" e coloca na segunda pilha
		p2.push(aux);
		
		p2.push("K"); //Acrescenta a letra "K" na segunda pilha
		System.out.println();
		
		while(!p2.isEmpty()) { // Mostra os valores da segunda pilha realizando o pop
			System.out.println(p2.pop());
		}
		
		} catch (Exception e){
			System.err.println(e.getMessage());
		}
	}
}