package vista;

import javax.swing.*;

import Controlador.Coordinador;

public class VentanaAcerca extends JDialog {

    private Object miCoordinador;

	public VentanaAcerca(JFrame padre, boolean modal) {
        super(padre, modal);
        setTitle("Acerca de");
        setSize(300,200);
        setLocationRelativeTo(null);

        JTextArea txt = new JTextArea(
        	    "DESARROLLADOR:\n" +
        	    "David Piraban Ruiz\n\n" +
        	    "PROGRAMA:\n" +
        	    "ADSO\n\n" +
        	    "FECHA:\n" +
        	    "14/04/2026\n\n" +
        	    "SISTEMA:\n" +
        	    "IMC - Modelo Vista Controlador (MVC)\n\n" +
        	    "DESCRIPCIÓN:\n" +
        	    "Este sistema permite clasificar a los individuos de acuerdo con su peso, " +
        	    "estatura y edad. A partir de estos datos, se calcula el Índice de Masa Corporal (IMC) " +
        	    "y se determina una clasificación del estado físico del usuario."
        	);
        add(txt);
    }

	public void setCoordinador(Coordinador c) {
		this.miCoordinador=miCoordinador;
		
	}
}