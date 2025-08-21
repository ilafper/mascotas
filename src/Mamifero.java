public class Mamifero extends Mascota{
    private String dieta;
    private String tipoPelaje;

    public Mamifero(String codigo, String nombre, String raza, int peso, int edad, String color, String clase, String dieta, String tipoPelaje){
        super(codigo, nombre, raza, peso, edad, color, clase);
        this.dieta=dieta;
        this.tipoPelaje=tipoPelaje;
    }
    public String getDieta(){
        return dieta;
    }

    public void setDieta(String dieta){
        this.dieta= dieta;
    }


    public String getTipoPelaje(){
        return tipoPelaje;
    }

    public void setTipoPelajeTipo(String tipoPelaje){
        this.tipoPelaje= tipoPelaje;
    }


}
