package es.studium;

import java.awt.Button;
import java.awt.Color;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Label;
import java.awt.TextField;

public class VistaConv {

	Frame ventana = new Frame("Convertidor");
	TextField txtReslt = new TextField(20);
	Label lblTxt = new Label("Introduzca un valor numérico", Label.CENTER);
	Label lblConf = new Label("Resultado ", Label.CENTER);

	Button btnCamb = new Button("Invertir conversiones");
	
	Button btnTemp = new Button("ºC <=> ºF");
	Button btnDin = new Button("€ <=> $");
	Button btnDis = new Button("km <=> mi");
	Button btnTemp2 = new Button("ºF <=> ºC");
	Button btnDin2 = new Button("$ <=> €");
	Button btnDis2 = new Button("mi <=> km");
	
	GridBagLayout gridbag = new GridBagLayout();
	GridBagConstraints gbc = new GridBagConstraints();
	
	public VistaConv() {
		
		ventana.setLayout(gridbag);
		ventana.setBackground(new Color(230, 107, 107));
		ventana.setSize(400, 400);
		ventana.setFont(new Font("SansSerif", 1, 12));
		
		gbc.insets = new Insets (10, 10, 10, 10);
		
		gbc.gridx = 0;
		gbc.gridy = 0;		
		gbc.gridwidth = 4;
		gbc.weightx = 1;
		gbc.weighty = 1;
		gbc.fill = GridBagConstraints.BOTH;
		gbc.anchor = GridBagConstraints.CENTER;
		ventana.add(lblTxt, gbc);
		
		gbc.gridy = 1;	
		ventana.add(txtReslt, gbc);
	
		gbc.gridy = 2;	
		ventana.add(lblConf, gbc);
		gbc.gridwidth = 1;
		
		gbc.gridy = 3;
		gbc.gridx = 0;
		ventana.add(btnTemp, gbc);
		btnTemp2.setVisible(false);
		ventana.add(btnTemp2, gbc);
		
		gbc.gridx = 1;
		ventana.add(btnDin, gbc);
		btnDin2.setVisible(false);
		ventana.add(btnDin2, gbc);
		
		gbc.gridx = 2;
		ventana.add(btnDis, gbc);
		btnDis2.setVisible(false);
		ventana.add(btnDis2, gbc);
		
		
		gbc.gridy = 4;
		gbc.gridx = 0;
		gbc.gridwidth = 3;
		ventana.add(btnCamb, gbc);
		
		ventana.setLocationRelativeTo(null);
		ventana.setResizable(false);
		ventana.setVisible(true);
	}
	
	
}

	
