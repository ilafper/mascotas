public class Mascota {
    private String codigo;
    private String nombre;
    private String raza;
    private int peso;
    private int edad;
    private String color;
    private String clase;

    public Mascota(String codigo, String nombre, String raza, int peso, int edad, String color, String clase){
        this.codigo=codigo;
        this.nombre=nombre;
        this.raza=raza;
        this.peso=peso;
        this.edad=edad;
        this.color=color;
        this.clase=clase;

    }

    public String getCodigo(){
        return codigo;
    }
    public String getNombre(){
        return nombre;
    }
    public String getRaza(){
        return raza;
    }
    public int getPeso(){
        return peso;
    }
    public int getEdad(){
        return edad;
    }
    public String getColor(){
        return color;
    }
    public String getClase(){
        return clase;
    }


    public void setCodigo(String codigo){
        this.codigo= codigo;
    }
    public void setNombre(String nombre){
        this.nombre= nombre;
    }
    public void setRaza(String raza){
        this.raza = raza;
    }
    public void setPeso(int peso){
        this.peso = peso;
    }
    public void setEdad(int edad){
        this.edad= edad;
    }
    public void setColor(String color){
        this.color= color;
    }
    public void setClase(String clase){
        this.clase= clase;
    }

    @Override
    public String toString() {
        return nombre + " (" + raza + ", " + edad + " años, " + peso + "kg, color " + color + ")";
    }

}


