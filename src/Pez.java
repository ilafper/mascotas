public class Pez extends Mascota{
    private String nAletas;
    private String branquias;

    public Pez(String codigo, String nombre, String raza, int peso, int edad, String color, String clase, String nAletas, String branquias){
        super(codigo, nombre, raza, peso, edad, color, clase);
        this.nAletas=nAletas;
        this.branquias=branquias;
    }
    public String getnAletas(){
        return nAletas;
    }

    public void setnAletas(String nAletas){
        this.nAletas= nAletas;
    }



    public String getBranquias(){
        return branquias;
    }

    public void setBranquias(String branquias){
        this.branquias= branquias;
    }


}

