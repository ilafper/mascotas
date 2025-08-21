public class Ave extends Mascota{
    private String embergadura;
    private String longitudPico;

    public Ave(String codigo, String nombre, String raza, int peso, int edad, String color, String clase, String longitudPico, String embergadura){
        super(codigo, nombre, raza, peso, edad, color, clase);
        this.embergadura=embergadura;
        this.longitudPico=longitudPico;
    }
    public String getEmbergadura(){
        return embergadura;
    }

    public void setEmbergadura(String embergadura){
        this.embergadura= embergadura;
    }



    public String getLongitudPico(){
        return longitudPico;
    }

    public void setLongitudPico(String longitudPico){
        this.longitudPico= longitudPico;
    }


}
