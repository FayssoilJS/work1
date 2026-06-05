package ma.enset.myapp;

import ma.enset.myapp.service.MyService;

public class MyApp {
	public static void main(String[] args) {
		if(args.length != 2) {
			System.out.println("Vous devez fournit 2 arguments !");
			return;
		}

		MyService service = new MyService();

		double a = Double.parseDouble(args[0]);
		double b = Double.parseDouble(args[1]);
		double result = service.compute(a, b);

		System.out.println(String.format("La somme de %s et %s est %s", a, b, result));
	}
}
