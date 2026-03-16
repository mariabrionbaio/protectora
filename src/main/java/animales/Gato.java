package animales;

public class Gato extends Animal{
    private double costeVeterinario;
    private double costeAlimento;

    public Gato(String id, String especie, String nombre, int edad, boolean vacunado, double costeAlimento, double costeVeterinario) {
        super(id, especie, nombre, edad, vacunado);
        this.costeAlimento = costeAlimento;
        this.costeVeterinario = costeVeterinario;
    }

    public double getCosteVeterinario() {
        return costeVeterinario;
    }

    public void setCosteVeterinario(double costeVeterinario) {
        this.costeVeterinario = costeVeterinario;
    }

    public double getCosteAlimento() {
        return costeAlimento;
    }

    public void setCosteAlimento(double costeAlimento) {
        this.costeAlimento = costeAlimento;
    }
    
    public double calcularCosteMensual(){
        return costeVeterinario + costeAlimento * 30;
    }

    @Override
    public String toString() {
        return super.toString() + ";" + costeVeterinario + ";" + costeAlimento;
    }
     
    
}
