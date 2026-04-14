package modelo;

public class persona {
    private String nombre;
    private int edad;
    private double peso;
    private double estatura;

    public persona(String nombre, int edad, double peso, double estatura) {
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
        this.estatura = estatura;
    }

    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public double getPeso() { return peso; }
    public double getEstatura() { return estatura; }

    public double calcularIMC() {
        return peso / (estatura * estatura);
    }

    public String clasificacion() {
        double imc = calcularIMC();
        if(imc < 18.5) return "Bajo peso";
        if(imc < 25) return "Normal";
        if(imc < 30) return "Sobrepeso";
        return "Obesidad";
    }
}