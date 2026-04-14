package vista;

import javax.swing.*;
import Controlador.Coordinador;
import java.awt.event.*;

public class VentanaRegistro extends JDialog implements ActionListener {

    private Coordinador c;

    JTextField txtNombre = new JTextField();
    JTextField txtEdad = new JTextField();
    JTextField txtPeso = new JTextField();
    JTextField txtEstatura = new JTextField();

    JButton btnGuardar = new JButton("Guardar");

    public VentanaRegistro(JFrame padre, boolean modal) {
        super(padre, modal);
        setTitle("Registro");
        setSize(300,250);
        setLayout(null);
        setLocationRelativeTo(null);

        txtNombre.setBounds(50,20,200,25);
        txtEdad.setBounds(50,50,200,25);
        txtPeso.setBounds(50,80,200,25);
        txtEstatura.setBounds(50,110,200,25);
        btnGuardar.setBounds(80,150,120,30);

        add(txtNombre); 
        add(txtEdad); 
        add(txtPeso); 
        add(txtEstatura);
        add(btnGuardar);

        btnGuardar.addActionListener(this);
    }

    public void setCoordinador(Coordinador c) { 
        this.c = c; 
    }

    public void actionPerformed(ActionEvent e) {

        if(c.validarTexto(txtNombre.getText()) &&
           c.validarNumero(txtEdad.getText()) &&
           c.validarNumero(txtPeso.getText()) &&
           c.validarNumero(txtEstatura.getText())) {

            c.registrar(txtNombre.getText(), txtEdad.getText(),
                        txtPeso.getText(), txtEstatura.getText());

            JOptionPane.showMessageDialog(this, "Guardado");
            dispose();

        } else {
            JOptionPane.showMessageDialog(this, "Datos inválidos");
        }
    }
}