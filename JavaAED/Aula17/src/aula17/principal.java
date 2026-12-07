package aula17;

public class principal {
	public static void main(String[] args) {
		digrafo objDigrafo = new digrafo(4);
		
		objDigrafo.construir(false);
		
		objDigrafo.ordernarTopologico();
	}

}
