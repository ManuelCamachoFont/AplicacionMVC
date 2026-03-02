package es.studium;

public class Modelo {

	private boolean viceversa = false;

	public void cambiarViceversa() {
		viceversa = !viceversa;
	}

	public boolean viceversa() {
		return viceversa;
	}

	public double calcular(double a, double b, String operacion) {
		switch (operacion) {
		case "sum":
			return (a + b);
		case "rest":
			return (a - b);
		case "mult":
			return (a * b);
		case "div":
			return (a / b);
		case "raiz":
			return (Math.pow(a, 1.0 / b));
		case "pot":
			return (Math.pow(a, b));
		default:
			return 0;
		}
	}

	public double convertir(double a, String convertidor) {
		if (!viceversa) {
			switch (convertidor) {
			case "CF":
				return ((a * 9.0 / 5) + 32);
			case "ED":
				return a * 1.18;
			case "KMM":
				return a * 0.621371;
			default:
				return 0;
			}
		} else {
			switch (convertidor) {
			case "FC":
				return (a - 32) * 5.0 / 9.0;
			case "DE":
				return a * 0.85;
			case "MKM":
				return a / 0.621371;
			default:
				return 0;
			}
		}
	}
	
	public String ayudaCalc() {
		return "";
	}
	
	public String ayudaConv() {
		return "";
	}
}
