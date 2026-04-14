package modelo;

import java.util.ArrayList;

public class procesos {

    private ArrayList<persona> lista = new ArrayList<>();

    public boolean validarTexto(String txt) {
        return !txt.trim().isEmpty();
    }

    public boolean validarNumero(String num) {
        try {
            double n = Double.parseDouble(num);
            return n > 0;
        } catch(Exception e) {
            return false;
        }
    }

    public void guardar(persona p) {
        lista.add(p);
    }

    public ArrayList<persona> obtenerLista() {
        return lista;
    }
}