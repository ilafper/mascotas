public class Reptil extends Mascota{
    private String tipoPiel;
    private String tipoLengua;

    public Reptil(String codigo, String nombre, String raza, int peso, int edad, String color, String clase, String tipoPiel, String tipoLengua){
        super(codigo, nombre, raza, peso, edad, color, clase);
        this.tipoLengua=tipoLengua;
        this.tipoPiel=tipoPiel;
    }
    public String getTipoPiel(){
        return tipoPiel;
    }

    public void setTipoPiel(String tipoPiel){
        this.tipoPiel= tipoPiel;
    }



    public String getTipoLengua(){
        return tipoLengua;
    }

    public void setTipoLengua(String tipoLengua){
        this.tipoLengua= tipoLengua;
    }


}
