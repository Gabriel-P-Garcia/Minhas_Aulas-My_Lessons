package aula14;

public class Principal {
	public static void main(String[] args) {
		int tamanho = 15;
		Arvore objArvore = new Arvore(3);
		
		for (int i = 0 ; i < tamanho ; i++) {
			objArvore.inserir((int) (tamanho * Math.random()));
		}
		
		objArvore.imprimir();
	}
}
