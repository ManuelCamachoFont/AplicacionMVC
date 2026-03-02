package es.studium;

import java.awt.Button;
import java.awt.Color;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.TextField;

public class VistaCalc {

	Frame ventana = new Frame("Calculadora");
	TextField txtReslt = new TextField(30);
	
	Button btn1 = new Button("1");
	Button btn2 = new Button("2");
	Button btn3 = new Button("3");
	Button btn4 = new Button("4");
	Button btn5 = new Button("5");
	Button btn6 = new Button("6");
	Button btn7 = new Button("7");
	Button btn8 = new Button("8");
	Button btn9 = new Button("9");
	Button btn0 = new Button("0");
	Button btnDec = new Button(".");
	
	Button btnSum = new Button("+");
	Button btnRest = new Button("-");
	Button btnMult = new Button("*");
	Button btnDiv = new Button("/");
	
	Button btnRaiz = new Button("√");
	Button btnPot = new Button("x^n");
	
	Button btnReslt = new Button("=");
	Button btnReset = new Button("CE");
	
	GridBagLayout gridbag = new GridBagLayout();
	GridBagConstraints gbc = new GridBagConstraints();
	
	
	
	public VistaCalc() {
		
		ventana.setLayout(gridbag);
		ventana.setBackground(Color.PINK);
		ventana.setSize(600, 400);
		ventana.setFont(new Font("SansSerif", 1, 12));
		txtReslt.setFont(new Font("Serif", 1, 42));
		
		gbc.insets = new Insets (2, 2, 2, 2);
		
		gbc.gridx = 0;
		gbc.gridy = 0;		
		gbc.gridwidth = 5;
		gbc.weightx = 1;
		gbc.weighty = 1;
		gbc.fill = GridBagConstraints.BOTH;
		txtReslt.setEditable(false);
		ventana.add(txtReslt, gbc);
		gbc.gridwidth = 1;
		
	
		gbc.gridy = 1;
		ventana.add(btn7, gbc);
		
		gbc.gridx = 1;
		ventana.add(btn8, gbc);
		
		gbc.gridx = 2;
		ventana.add(btn9, gbc);
		
		gbc.gridx = 3;
		ventana.add(btnSum, gbc);
		
		gbc.gridx = 4;
		ventana.add(btnRest, gbc);
		
		gbc.gridx = 0;
		gbc.gridy = 2;
		ventana.add(btn4, gbc);
		
		gbc.gridx = 1;
		ventana.add(btn5, gbc);
		
		gbc.gridx = 2;
		ventana.add(btn6, gbc);
		
		gbc.gridx = 3;
		ventana.add(btnMult, gbc);
		
		gbc.gridx = 4;
		ventana.add(btnDiv, gbc);
		
		gbc.gridy = 3;
		gbc.gridx = 0;
		ventana.add(btn1, gbc);
		
		gbc.gridx = 1;
		ventana.add(btn2, gbc);
		
		gbc.gridx = 2;
		ventana.add(btn3, gbc);
		
		gbc.gridx = 3;
		ventana.add(btnRaiz, gbc);
		
		gbc.gridx = 4;
		ventana.add(btnPot, gbc);
		
		gbc.gridy = 4;
		gbc.gridx = 0;
		gbc.gridwidth = 3;
		ventana.add(btn0, gbc);
		
		gbc.gridwidth = 2;
		gbc.gridx = 3;
		ventana.add(btnReslt, gbc);
		
		gbc.gridy = 5;
		gbc.gridx = 0;
		gbc.gridwidth = 3;
		ventana.add(btnDec, gbc);
		
		gbc.gridwidth = 2;
		gbc.gridx = 3;
		ventana.add(btnReset, gbc);
		
		ventana.setLocationRelativeTo(null);
		ventana.setResizable(false);
		ventana.setVisible(true);
	}
	
}

