package animales;

public class Perro extends Animal {
    private String tamano;
    private double costeAlimento;

    public Perro(String id, String especie, String nombre, int edad, boolean vacunado, String tamano, double costeAlimento) {
        super(id, especie, nombre, edad, vacunado);
        this.tamano = tamano;
        this.costeAlimento = costeAlimento;
    }

    public String getTamano() {
        return tamano;
    }

    public void setTamano(String tamano) {
        this.tamano = tamano;
    }

    public double getCosteAlimento() {
        return costeAlimento;
    }

    public void setCosteAlimento(double costeAlimento) {
        this.costeAlimento = costeAlimento;
    }

    @Override
    public String toString() {
        return super.toString() + ", tamaño=" + tamano + ", costeAlimento=" + costeAlimento + "}";
 
    }
    
    public double calcularCosteMensual(){
        return costeAlimento * 30;
    }
}
