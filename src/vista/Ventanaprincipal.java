package vista;

import javax.swing.*;
import Controlador.Coordinador;
import java.awt.event.*;

public class Ventanaprincipal extends JFrame implements ActionListener {

    private Coordinador c;
    JButton btnRegistro = new JButton("Registrar");
    JButton btnConsulta = new JButton("Consultar");
    JButton btnAcerca = new JButton("Acerca de");

    public Ventanaprincipal() {
        setTitle("Sistema IMC");
        setSize(300,200);
        setLayout(null);
        setLocationRelativeTo(null);

        btnRegistro.setBounds(50,30,200,30);
        btnConsulta.setBounds(50,70,200,30);
        btnAcerca.setBounds(50,110,200,30);

        add(btnRegistro); add(btnConsulta); add(btnAcerca);

        btnRegistro.addActionListener(this);
        btnConsulta.addActionListener(this);
        btnAcerca.addActionListener(this);
    }

    public void setCoordinador(Coordinador c) { this.c = c; }

    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==btnRegistro) c.mostrarRegistro();
        if(e.getSource()==btnConsulta) c.mostrarConsulta();
        if(e.getSource()==btnAcerca) c.mostrarAcerca();
    }
}