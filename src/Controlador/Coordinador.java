package Controlador;

import modelo.*;
import vista.*;
import java.util.ArrayList;

public class Coordinador {

    private Ventanaprincipal vPrincipal;
    private VentanaRegistro vRegistro;
    private VentanaConsulta vConsulta;
    private VentanaAcerca Acerca;

    private procesos procesos;

    public void setVPrincipal(Ventanaprincipal v) { this.vPrincipal = v; }
    public void setVRegistro(VentanaRegistro v) { this.vRegistro = v; }
    public void setVConsulta(VentanaConsulta v) { this.vConsulta = v; }
    public void setVAcerca(VentanaAcerca v) { this.Acerca = v; }
    public void setProcesos(procesos p) { this.procesos = p; }

    
    public void mostrarPrincipal() { vPrincipal.setVisible(true); }
    public void mostrarRegistro() { vRegistro.setVisible(true); }
    public void mostrarConsulta() {
        vConsulta.cargarTabla(procesos.obtenerLista());
        vConsulta.setVisible(true);
    }
    public void mostrarAcerca() { Acerca.setVisible(true); }

    
    public boolean validarTexto(String t) { return procesos.validarTexto(t); }
    public boolean validarNumero(String n) { return procesos.validarNumero(n); }

    public void registrar(String nombre, String edad, String peso, String estatura) {
        persona p = new persona(
                nombre,
                Integer.parseInt(edad),
                Double.parseDouble(peso),
                Double.parseDouble(estatura)
        );
        procesos.guardar(p);
    }

    public ArrayList<persona> getLista() {
        return procesos.obtenerLista();
    }
}