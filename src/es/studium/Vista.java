package es.studium;

import java.awt.Button;
import java.awt.Color;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Label;

public class Vista {

	Frame ventana = new Frame("Menú principal");
	Label lblTxt = new Label ("Aplicación multiusos", Label.CENTER);
	
	Button btnCalc = new Button ("Calculadora");
	Button btnConv = new Button ("Convertidor");
	Button btnAyu = new Button ("Ayuda");
	
	GridBagLayout gridbag = new GridBagLayout();
	GridBagConstraints gbc = new GridBagConstraints();
	
	public Vista() {
		
		ventana.setLayout(gridbag);
		ventana.setBackground(new Color(217, 176, 97));
		ventana.setSize(350, 250);
		lblTxt.setFont(new Font("SansSerif", 2, 22));
		
		gbc.insets = new Insets (10, 10, 10, 10);
		
		gbc.gridx = 0;
		gbc.gridy = 0;		
		gbc.anchor = GridBagConstraints.CENTER;
		ventana.add(lblTxt, gbc);
		
		gbc.gridy = 1;	
		ventana.add(btnCalc, gbc);
		
		gbc.gridy = 2;	
		ventana.add(btnConv, gbc);
		
		gbc.gridy = 3;	
		ventana.add(btnAyu, gbc);
		
		ventana.setLocationRelativeTo(null);
		ventana.setResizable(false);
		ventana.setVisible(true);
	}
	
	public static void main(String[] args) {

		new Vista();

	}
	
}
