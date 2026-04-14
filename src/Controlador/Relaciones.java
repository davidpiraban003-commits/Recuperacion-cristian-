package Controlador;

import modelo.procesos;
import vista.VentanaAcerca;
import vista.VentanaConsulta;
import vista.VentanaRegistro;
import vista.Ventanaprincipal;

public class Relaciones {

    public Relaciones() {

        // Vistas
        Ventanaprincipal vp = new Ventanaprincipal();
        VentanaRegistro vr = new VentanaRegistro(vp, true);
        VentanaConsulta vc = new VentanaConsulta(vp, true);
        VentanaAcerca va = new VentanaAcerca(vp, true);

        // Modelo
        procesos procesos = new procesos();

        // Coordinador
        Coordinador c = new Coordinador();

        // Conectar vistas con coordinador
        vp.setCoordinador(c);
        vr.setCoordinador(c);
        vc.setCoordinador(c);
        va.setCoordinador(c);

        // Conectar coordinador
        c.setVPrincipal(vp);
        c.setVRegistro(vr);
        c.setVConsulta(vc);
        c.setVAcerca(va);
        c.setProcesos(procesos);

        c.mostrarPrincipal();
    }
}