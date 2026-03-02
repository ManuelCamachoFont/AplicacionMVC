package es.studium;

import java.awt.Button;
import java.awt.Color;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.TextArea;

public class VistaAyu {

	Frame ventana = new Frame("Ayuda");
	TextArea txtInfo = new TextArea();
	
	Button btnAyuCalc = new Button("Calculadora");
	Button btnAyuConv = new Button("Convertidor");
	Button btnAyuMas = new Button ("Más...");
	
	GridBagLayout gridbag = new GridBagLayout();
	GridBagConstraints gbc = new GridBagConstraints();
	
	public VistaAyu() {
		
		ventana.setLayout(gridbag);
		ventana.setSize(400, 300);
		ventana.setBackground(Color.CYAN);
		
		gbc.insets = new Insets (10, 10, 10, 10);
		gbc.fill = GridBagConstraints.HORIZONTAL;
		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.weightx = 1;
		ventana.add(btnAyuCalc, gbc);
		
		gbc.gridx = 1;
		ventana.add(btnAyuConv, gbc);
		
		gbc.gridx = 2;
		ventana.add(btnAyuMas, gbc);
		
		gbc.gridx = 0;
		gbc.gridy = 1;
		gbc.gridwidth = 3;
		txtInfo.setEditable(false);
		txtInfo.setVisible(true);
		ventana.add(txtInfo, gbc);
		
		ventana.setLocationRelativeTo(null);
		ventana.setResizable(false);
		ventana.setVisible(true);
		
	}
	
	public static void main(String[] args) {

		new VistaAyu();

	}

}
