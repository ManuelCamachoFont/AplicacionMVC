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
			return a;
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
				return a;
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
				return a;
			}
		}
	}
	
	public String ayudaCalc() {
		return "----------------------------------------------------------------------------------------------------"
				+ "\n \t \t Ayuda con el programa calculadora "
				+ "\n----------------------------------------------------------------------------------------------------"
				+ "\n El programa calculadora está diseñado para realizar distintos cálculos "
				+ "\n aritméticos. A medida que salgan nuevas versiones se irán actualizando "
				+ "\n con más funcionalidades. Por ahora consta de las cuatro operaciones "
				+ "\n básicas (Suma, resta, multiplicación, división) y hemos incluído el "
				+ "\n cálculo de raíces y potencias."
				+ "\n"
				+ "\n Para realizar cualquier operación primero escriba un número pulsando"
				+ "\n los dígitos en pantalla, luego seleccione que operación desea realizar"
				+ "\n y a continuación escriba el siguiente número con el que quiere llevar"
				+ "\n a cabo dicha operación. Finalice la operación presionando el botón igual"
				+ "\n que se encuentra en la esquina inferior derecha."
				+ "\n"
				+ "\n Esta calculadora sólo puede realizar las operaciones una a una. Si se"
				+ "\n equivoca al escribir un número o desea comenzar los cálculos de nuevo"
				+ "\n existe un botón llamado CE que sirve para reiniciar la calculadora."
				+ "\n ";
	
	}
	
	public String ayudaConv() {
		return "----------------------------------------------------------------------------------------------------"
				+ "\n \t \t Ayuda con el programa convertidor "
				+ "\n----------------------------------------------------------------------------------------------------"
				+ "\n Este programa llamado convertidor sirve para llevar la conversión de "
				+ "\n diversas unidades de medidas estándares globales. En el mundo se usan"
				+ "\n diferentes tipos de medidas basados en la localización, cada país"
				+ "\n se basa en unos estándares distintos aunque suele haber diferentes"
				+ "\n agrupaciones establecidas."
				+ "\n"
				+ "\n Gracias a este programa podremos trabajar con cualquier medida, pero"
				+ "\n hay que mantenerlo actualizado ya que las monetarias fluctúan con"
				+ "\n el paso del tiempo."
				+ "\n"
				+ "\n Este programa es muy sencillo, simplemente escribimos el valor en el "
				+ "\n campo de texto y al pulsar luego cualquiera de los botones pasamos de"
				+ "\n una unidad a otra, leyendo de izquierdas a derecha, ejemplo: si pulsamos"
				+ "\n un botón que pone '€<=>$' estaremos convirtiendo Euros en Dólares, y con"
				+ "\n esto hay que destacar que existe un botón central llamado 'Intercambiar'"
				+ "\n que sirve para cambiar el orden de la conversión, que sea reversa."
				+ "\n ";
	}
	
	public String ayudaMas() {
		return "----------------------------------------------------------------------------------------------------"
				+ "\n \t \t \t Más ayuda "
				+ "\n----------------------------------------------------------------------------------------------------"
				+ "\n Para más ayuda con el programa o cualquier sugerencia no dude contactar"
				+ "\n con el desarrollador del programa. Envíe un email a la siguiente dirección."
				+ "\n mcamacho25@grupostudium.com"
				+ "\n"
				+ "\n Gracias por usar nuestro programa y confiar en nosotros"
				+ "\n Manuel";
	}
}
