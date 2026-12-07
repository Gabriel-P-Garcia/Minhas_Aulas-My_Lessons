package aula17;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class digrafo {
	
	//Propriedades da classe
	private boolean[][] matriz = null;
	
	// Método construtor cheio da classe
	public digrafo(int tamanho) {
		matriz = new boolean[tamanho][tamanho];
	}
	
	//Métodos da classe
	public void construir(boolean aleatorio) {
		boolean adjacencia = false;
		
		for (int i = 0 ;i < matriz.length ; i++) {
			for (int j = 0 ; j < matriz.length ; j++) {
				if (aleatorio) {
					adjacencia = (((int) (10 * Math.random())) == 0);
				} else {
					BufferedReader leitor = new BufferedReader (new InputStreamReader(System.in));
					
					try {
						System.out.print("Digite <s> se o vértice " + j + " for pre-requisito do vértice " + i + ": ");
						adjacencia = leitor.readLine().equalsIgnoreCase("s");
					} catch (Exception e) {}
				}
				matriz[i][j] = adjacencia;
			}
		}
	}
	
	private void ordernarTopologicoRecursivo(boolean visitado[], int vertice) {
		visitado[vertice] = true;
		
		for (int i = 0 ; i < matriz.length ; i++) {
			if (matriz[vertice][i]) {
				if(! visitado[i]) {
					ordernarTopologicoRecursivo(visitado, i);
				}
			}
		}
		
		System.out.print(vertice + ", ");
	}
	
	public void ordernarTopologico() {
		boolean visitado[] = new boolean[matriz.length];
		
		for (int vertice = 0 ; vertice < matriz.length ; vertice ++) {
			if (! visitado[vertice]) {
				ordernarTopologicoRecursivo(visitado,vertice);
			}
		}
		System.out.println();
	}
}
