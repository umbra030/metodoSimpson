package control;

public class ControleSimpson {
	
	public static double f(double x) {
		
		return x * x;  //definição da função
		
	}
	
	public static double simpson13(double a, double b, int n) {
		
		if(n % 2 != 0) throw new IllegalArgumentException("N deve ser par.");
		
		double h = (b - a) / n;
		double soma = f(a) + f(b);
		
		for(int i = 1; i < n; i ++) {
			
			double x = a + i * h;
			soma += (i % 2 == 0 ? 2 : 4) * f(x);
			
		}
		
		return soma * (h / 3.0);
		
	}
	
	public static double simpson38(double a, double b, int n) {
		
		if(n % 3 != 0) throw new IllegalArgumentException("N deve ser múltiplo de 3.");
		
		double h = (b - a) / n;
		double soma = f(a) + f(b);
		
		for(int i = 1; i < n; i++) {
			
			double x = a + i * h;
			soma += (i % 3 == 0 ? 2 : 3) * f(x);
			
		}
		
		return soma * 3 * h / 8.0;
		
	}

	public static void main(String[] args) {
	
		double a = 0;
		double b = 1;
		int n13 = 2; //par
		int n38 = 6; //múltiplo de 3
		
		System.out.println("Simpson13: " + simpson13(a, b, n13));
		System.out.println("Simpson38: " + simpson38(a, b, n38));

	}

}
