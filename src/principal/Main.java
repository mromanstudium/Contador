package principal;

public class Main {
	public static void main(String[] args) {
		Contador c = new Contador();
		c.incrementar();
		System.out.println("Valor: " + c.getNumero());
	}
}
