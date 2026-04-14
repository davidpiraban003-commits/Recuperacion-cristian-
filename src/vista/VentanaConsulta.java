package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import Controlador.Coordinador;
import modelo.persona;
import java.util.ArrayList;

public class VentanaConsulta extends JDialog {

    private Coordinador c;
    JTable tabla;
    DefaultTableModel modelo;

    public VentanaConsulta(JFrame padre, boolean modal) {
        super(padre, modal);
        setTitle("Consulta");
        setSize(600,300);
        setLocationRelativeTo(null);

        modelo = new DefaultTableModel();
        modelo.addColumn("Nombre");
        modelo.addColumn("Edad");
        modelo.addColumn("Peso");
        modelo.addColumn("Estatura");
        modelo.addColumn("IMC");
        modelo.addColumn("Clasificación");

        tabla = new JTable(modelo);
        add(new JScrollPane(tabla));
    }

    public void setCoordinador(Coordinador c) { this.c = c; }

    public void cargarTabla(ArrayList<persona> lista) {
        modelo.setRowCount(0);

        for(persona p : lista) {
            modelo.addRow(new Object[]{
                p.getNombre(),
                p.getEdad(),
                p.getPeso(),
                p.getEstatura(),
                String.format(" p.calcularIMC"),
                p.clasificacion()
            });
        }
    }
}