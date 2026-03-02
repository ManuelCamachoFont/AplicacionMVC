package es.studium;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Controlador extends WindowAdapter implements ActionListener {

	private Vista v;
	private Modelo m;
	private VistaCalc vcalc;
	private VistaConv vconv;
	private VistaAyu vayu;

	private double numero1 = 0;
	private String operacion = "";

	public Controlador(Vista vista, Modelo modelo) {

		this.v = vista;
		this.m = modelo;
		v.ventana.addWindowListener(this);
		v.btnCalc.addActionListener(this);
		v.btnConv.addActionListener(this);
		v.btnAyu.addActionListener(this);

	}

	@Override
	public void actionPerformed(ActionEvent e) {

		if (e.getSource().equals(v.btnCalc)) {
			v.ventana.dispose();
			vcalc = new VistaCalc();
			vcalc.ventana.addWindowListener(this);
			vcalc.btn0.addActionListener(this);
			vcalc.btn1.addActionListener(this);
			vcalc.btn2.addActionListener(this);
			vcalc.btn3.addActionListener(this);
			vcalc.btn4.addActionListener(this);
			vcalc.btn5.addActionListener(this);
			vcalc.btn6.addActionListener(this);
			vcalc.btn7.addActionListener(this);
			vcalc.btn8.addActionListener(this);
			vcalc.btn9.addActionListener(this);
			vcalc.btnDec.addActionListener(this);
			vcalc.btnSum.addActionListener(this);
			vcalc.btnRest.addActionListener(this);
			vcalc.btnMult.addActionListener(this);
			vcalc.btnDiv.addActionListener(this);
			vcalc.btnRaiz.addActionListener(this);
			vcalc.btnPot.addActionListener(this);
			vcalc.btnReslt.addActionListener(this);
			vcalc.btnReset.addActionListener(this);

		} else if (vcalc != null && e.getSource().equals(vcalc.btn0)) {
			vcalc.txtReslt.setText(vcalc.txtReslt.getText() + "0");
		} else if (vcalc != null && e.getSource().equals(vcalc.btn1)) {
			vcalc.txtReslt.setText(vcalc.txtReslt.getText() + "1");
		} else if (vcalc != null && e.getSource().equals(vcalc.btn2)) {
			vcalc.txtReslt.setText(vcalc.txtReslt.getText() + "2");
		} else if (vcalc != null && e.getSource().equals(vcalc.btn3)) {
			vcalc.txtReslt.setText(vcalc.txtReslt.getText() + "3");
		} else if (vcalc != null && e.getSource().equals(vcalc.btn4)) {
			vcalc.txtReslt.setText(vcalc.txtReslt.getText() + "4");
		} else if (vcalc != null && e.getSource().equals(vcalc.btn5)) {
			vcalc.txtReslt.setText(vcalc.txtReslt.getText() + "5");
		} else if (vcalc != null && e.getSource().equals(vcalc.btn6)) {
			vcalc.txtReslt.setText(vcalc.txtReslt.getText() + "6");
		} else if (vcalc != null && e.getSource().equals(vcalc.btn7)) {
			vcalc.txtReslt.setText(vcalc.txtReslt.getText() + "7");
		} else if (vcalc != null && e.getSource().equals(vcalc.btn8)) {
			vcalc.txtReslt.setText(vcalc.txtReslt.getText() + "8");
		} else if (vcalc != null && e.getSource().equals(vcalc.btn9)) {
			vcalc.txtReslt.setText(vcalc.txtReslt.getText() + "9");
		} else if (vcalc != null && e.getSource().equals(vcalc.btnDec)) {
			if (vcalc.txtReslt.getText().isEmpty()) {
				vcalc.txtReslt.setText("0.");
			} else if (!vcalc.txtReslt.getText().contains(".")) {
				vcalc.txtReslt.setText(vcalc.txtReslt.getText() + ".");
			}
		} else if (vcalc != null && e.getSource().equals(vcalc.btnSum)) {
			if (!vcalc.txtReslt.getText().isEmpty()) {
				numero1 = Double.parseDouble(vcalc.txtReslt.getText());
				operacion = "sum";
				vcalc.txtReslt.setText("");
			}
		} else if (vcalc != null && e.getSource().equals(vcalc.btnRest)) {
			if (!vcalc.txtReslt.getText().isEmpty()) {
				numero1 = Double.parseDouble(vcalc.txtReslt.getText());
				operacion = "rest";
				vcalc.txtReslt.setText("");
			}
		} else if (vcalc != null && e.getSource().equals(vcalc.btnMult)) {
			if (!vcalc.txtReslt.getText().isEmpty()) {
				numero1 = Double.parseDouble(vcalc.txtReslt.getText());
				operacion = "mult";
				vcalc.txtReslt.setText("");
			}
		} else if (vcalc != null && e.getSource().equals(vcalc.btnDiv)) {
			if (!vcalc.txtReslt.getText().isEmpty()) {
				numero1 = Double.parseDouble(vcalc.txtReslt.getText());
				operacion = "div";
				vcalc.txtReslt.setText("");
			}
		} else if (vcalc != null && e.getSource().equals(vcalc.btnRaiz)) {
			if (!vcalc.txtReslt.getText().isEmpty()) {
				numero1 = Double.parseDouble(vcalc.txtReslt.getText());
				operacion = "raiz";
				vcalc.txtReslt.setText("");
			}
		} else if (vcalc != null && e.getSource().equals(vcalc.btnPot)) {
			if (!vcalc.txtReslt.getText().isEmpty()) {
				numero1 = Double.parseDouble(vcalc.txtReslt.getText());
				operacion = "pot";
				vcalc.txtReslt.setText("");
			}
		} else if (vcalc != null && e.getSource().equals(vcalc.btnReslt)) {
			if (!vcalc.txtReslt.getText().isEmpty()) {
				double numero2 = Double.parseDouble(vcalc.txtReslt.getText());
				if (operacion.equals("div") && numero2 == 0) {
					vcalc.txtReslt.setText("Error, no se puede dividir por 0");
				} else if (operacion.equals("raiz") && numero1 < 0) {
					vcalc.txtReslt.setText("Error, no se puede realizar esta operación");
				} else {
					double resultado = m.calcular(numero1, numero2, operacion);
					String resultadoFormateado = String.format("%.2f", resultado);
					resultadoFormateado = resultadoFormateado.replace(',', '.');
					vcalc.txtReslt.setText(resultadoFormateado);
					operacion = "";
				}
			}
		} else if (vcalc != null && e.getSource().equals(vcalc.btnReset))

		{
			vcalc.txtReslt.setText("");
			numero1 = 0;
			operacion = "";
		}

		else if (e.getSource().equals(v.btnConv)) {
			v.ventana.dispose();
			vconv = new VistaConv();
			vconv.ventana.addWindowListener(this);
			vconv.btnCamb.addActionListener(this);
			vconv.btnTemp.addActionListener(this);
			vconv.btnDin.addActionListener(this);
			vconv.btnDis.addActionListener(this);
			vconv.btnTemp2.addActionListener(this);
			vconv.btnDin2.addActionListener(this);
			vconv.btnDis2.addActionListener(this);
		} else if (vconv != null && e.getSource().equals(vconv.btnCamb)) {
			m.cambiarViceversa();
			if (m.viceversa()) {
				vconv.ventana.setBackground(new Color(152, 219, 162));
				vconv.lblTxt.setBackground(new Color(152, 219, 162));
				vconv.lblConf.setBackground(new Color(152, 219, 162));
				vconv.btnTemp.setVisible(false);
				vconv.btnDin.setVisible(false);
				vconv.btnDis.setVisible(false);
				vconv.btnTemp2.setVisible(true);
				vconv.btnDin2.setVisible(true);
				vconv.btnDis2.setVisible(true);
			} else {
				vconv.ventana.setBackground(new Color(230, 107, 107));
				vconv.lblTxt.setBackground(new Color(230, 107, 107));
				vconv.lblConf.setBackground(new Color(230, 107, 107));
				vconv.btnTemp.setVisible(true);
				vconv.btnDin.setVisible(true);
				vconv.btnDis.setVisible(true);
				vconv.btnTemp2.setVisible(false);
				vconv.btnDin2.setVisible(false);
				vconv.btnDis2.setVisible(false);
			}
			vconv.ventana.repaint();
			vconv.ventana.validate();
		} else if (vconv != null && e.getSource().equals(vconv.btnTemp2)) {
			try {
				double numero = Double.parseDouble(vconv.txtReslt.getText());
				double resultado = m.convertir(numero, "FC");
				String resultadoFormateado = String.format("%.2f", resultado);
				resultadoFormateado = resultadoFormateado.replace(',', '.');
				vconv.txtReslt.setText(resultadoFormateado);
				vconv.lblConf
						.setText(numero + " grados Fahrenheit equivalen a " + resultadoFormateado + " grados Celsius.");
				vconv.ventana.pack();
			} catch (NumberFormatException nfe) {
				vconv.txtReslt.setText("Error, escriba un número válido");
			}
		} else if (vconv != null && e.getSource().equals(vconv.btnDin2)) {
			try {
				double numero = Double.parseDouble(vconv.txtReslt.getText());
				if (numero > 0) {
					double resultado = m.convertir(numero, "DE");
					String resultadoFormateado = String.format("%.2f", resultado);
					resultadoFormateado = resultadoFormateado.replace(',', '.');
					vconv.lblConf.setText(numero + " $ equivalen a " + resultadoFormateado + " €.");
					vconv.ventana.pack();
				} else {
					vconv.lblConf.setText("La moneda no puede ser negativa");
				}
			} catch (NumberFormatException nfe) {
				vconv.txtReslt.setText("Error, escriba un número válido");
			}
		} else if (vconv != null && e.getSource().equals(vconv.btnDis2)) {
			try {
				double numero = Double.parseDouble(vconv.txtReslt.getText());
				if (numero > 0) {
					double resultado = m.convertir(numero, "MKM");
					String resultadoFormateado = String.format("%.2f", resultado);
					resultadoFormateado = resultadoFormateado.replace(',', '.');
					vconv.lblConf.setText(numero + " millas equivalen a " + resultadoFormateado + " kilómetros.");
					vconv.ventana.pack();
				} else {
					vconv.lblConf.setText("La distancia no puede ser negativa");
				}
			} catch (NumberFormatException nfe) {
				vconv.txtReslt.setText("Error, escriba un número válido");
			}
		} else if (vconv != null && e.getSource().equals(vconv.btnTemp)) {
			try {
				double numero = Double.parseDouble(vconv.txtReslt.getText());
				double resultado = m.convertir(numero, "CF");
				String resultadoFormateado = String.format("%.2f", resultado);
				resultadoFormateado = resultadoFormateado.replace(',', '.');
				vconv.lblConf
						.setText(numero + " grados Celsius equivalen a " + resultadoFormateado + " grados Fahrenheit.");
				vconv.ventana.pack();
			} catch (NumberFormatException nfe) {
				vconv.txtReslt.setText("Error, escriba un número válido");
			}
		} else if (vconv != null && e.getSource().equals(vconv.btnDin)) {
			try {
				double numero = Double.parseDouble(vconv.txtReslt.getText());
				if (numero > 0) {
					double resultado = m.convertir(numero, "ED");
					String resultadoFormateado = String.format("%.2f", resultado);
					resultadoFormateado = resultadoFormateado.replace(',', '.');
					vconv.lblConf.setText(numero + " € equivalen a " + resultadoFormateado + " $.");
					vconv.ventana.pack();
				} else {
					vconv.lblConf.setText("El valor monetario no puede ser negativo");
				}
			} catch (NumberFormatException nfe) {
				vconv.txtReslt.setText("Error, escriba un número válido");
			}
		} else if (vconv != null && e.getSource().equals(vconv.btnDis)) {
			try {
				double numero = Double.parseDouble(vconv.txtReslt.getText());
				if (numero > 0) {
					double resultado = m.convertir(numero, "KMM");
					String resultadoFormateado = String.format("%.2f", resultado);
					resultadoFormateado = resultadoFormateado.replace(',', '.');
					vconv.lblConf.setText(numero + " kilómetros equivalen a " + resultadoFormateado + " millas.");
					vconv.ventana.pack();
				} else {
					vconv.lblConf.setText("La distancia no puede ser negativa");
				}
			} catch (NumberFormatException nfe) {
				vconv.txtReslt.setText("Error, escriba un número válido");
			}
		} else if (e.getSource().equals(v.btnAyu)) {
			v.ventana.dispose();
			vayu = new VistaAyu();
			vayu.ventana.addWindowListener(this);
			vayu.btnAyuCalc.addActionListener(this);
			vayu.btnAyuConv.addActionListener(this);
			vayu.btnAyuMas.addActionListener(this);
		} else if (vayu != null && e.getSource().equals(vayu.btnAyuCalc)) {
			vayu.txtInfo.setText(m.ayudaCalc());
			vayu.txtInfo.setVisible(true);
			vayu.ventana.pack();
		} else if (vayu != null && e.getSource().equals(vayu.btnAyuConv)) {
			vayu.txtInfo.setText(m.ayudaConv());
			vayu.txtInfo.setVisible(true);
			vayu.ventana.pack();
		} else if (vayu != null && e.getSource().equals(vayu.btnAyuMas)) {
			vayu.txtInfo.setText(m.ayudaMas());
			vayu.txtInfo.setVisible(true);
			vayu.ventana.pack();
		}

	}

	@Override
	public void windowClosing(WindowEvent e) {

		if (e.getSource().equals(v.ventana)) {
			System.exit(0);
		} else if (vcalc != null && e.getSource().equals(vcalc.ventana)) {
			vcalc.ventana.dispose();
			v.ventana.setVisible(true);
		} else if (vconv != null && e.getSource().equals(vconv.ventana)) {
			vconv.ventana.dispose();
			v.ventana.setVisible(true);
		} else if (vayu != null && e.getSource().equals(vayu.ventana)) {
			vayu.ventana.dispose();
			v.ventana.setVisible(true);
		}
	}

}
