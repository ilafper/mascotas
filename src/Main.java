import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        mostrarMenu(); // llamamos al menú
    }

    public static void mostrarMenu() {
        Scanner sc = new Scanner(System.in);
        int opcion;
        Mascota m1 = new Mascota("mascota1","bobby","pastor aleman", 19,10,"marron");
        Mascota m2 = new Mascota("mascota2","Luna","Labrador", 5, 25,"Negro");
        Mascota m3 = new Mascota("mascota3","Max","Golden Retriever", 3, 30,"Dorado");
        Mascota m4 = new Mascota("mascota4","Rocky","Bulldog", 7, 20,"Blanco");
        Mascota m5 = new Mascota("mascota5","Nala","Husky", 4, 18,"Gris");
        Mascota m6 = new Mascota("mascota6","Simba","Chihuahua", 2, 5,"Beige");

        ArrayList<Mascota> listaMascotas  = new ArrayList<>();
        listaMascotas.add(m1);
        listaMascotas.add(m2);
        listaMascotas.add(m3);
        listaMascotas.add(m4);
        listaMascotas.add(m5);
        listaMascotas.add(m6);


        do {
            System.out.println("===== MENÚ PRINCIPAL =====");
            System.out.println("1. Mostrar mascotas");
            System.out.println("2. Crear nueva mascota");
            System.out.println("3. Eliminar mascota");
            System.out.println("4. Modificar mascota");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("------LISTA DE MASCOTAS-----");
                    for (Mascota mascota : listaMascotas) {
                        System.out.println(mascota.getCodigo()+"-->"+ "Nombre: "+mascota.getNombre()+ ",  Raza: "+mascota.getRaza() + ",  Peso: "+mascota.getPeso() + ",  Edad: "+mascota.getEdad() + ",  Color: "+mascota.getColor());
                    }
                    break;
                case 2:

                    Scanner menu = new Scanner (System.in);


                    String codi= "mascota" + (listaMascotas.size() + 1);

                    System.out.println("Nombre de la mascota");
                    String nombre= menu.nextLine();
                    System.out.println("Raza de la mascota");
                    String raza= menu.nextLine();
                    System.out.println("Peso de la mascota");
                    int peso= menu.nextInt();
                    System.out.println("Edad de la mascota");
                    int edad= menu.nextInt();
                    System.out.println("Color de la mascota");
                    String color= menu.nextLine();
                    Mascota nuevaMascota = new Mascota(codi, nombre, raza, edad, peso, color);
                    listaMascotas.add(nuevaMascota);
                    System.out.println(nuevaMascota.getCodigo()+"-->"+ "Nombre: "+nuevaMascota.getNombre()+ ",  Raza: "+nuevaMascota.getRaza() + ",  Peso: "+nuevaMascota.getPeso() + ",  Edad: "+nuevaMascota.getEdad() + ",  Color: "+nuevaMascota.getColor());
                    //System.out.println("La nueva mascota es: "+ nuevaMascota);
                    break;
                case 3:
                    Scanner menu2 = new Scanner (System.in);
                    for (int i = 0; i <listaMascotas.size() ; i++) {
                        Mascota mascota = listaMascotas.get(i);
                        System.out.println(i+1+"."+ mascota.getCodigo()+"("+ "Nombre: "+mascota.getNombre()+ ", Raza: "+ mascota.getRaza()+ ", Edad: "+ mascota.getEdad()+", Peso: "+mascota.getPeso()+", Color: " + mascota.getColor()+ ")");
                    }
                    System.out.print("Introduce una opcion: ");
                    int mascotaSelecionada = menu2.nextInt();

                    if (mascotaSelecionada>=1 && mascotaSelecionada<= listaMascotas.size()){
                        listaMascotas.remove(mascotaSelecionada-1);
                    }
                    System.out.println("Se ha eliminado a la mascota:"+ mascotaSelecionada);
                    break;
                case 4:
                    Scanner menu4 = new Scanner(System.in);
                    for (int i = 0; i <listaMascotas.size() ; i++) {
                        Mascota mascota = listaMascotas.get(i);
                        System.out.println(i+1+"."+ mascota.getCodigo()+"("+ "Nombre: "+mascota.getNombre()+ ", Raza: "+ mascota.getRaza()+ ", Edad: "+ mascota.getEdad()+", Peso: "+mascota.getPeso()+", Color: " + mascota.getColor()+ ")");
                    }
                    System.out.print("Introduce la mascota a modificar: ");
                    int option = menu4.nextInt() - 1;
                    Mascota mascotaModi = listaMascotas.get(option);

                    do{
                        System.out.println("----- Escoge el campo a modificar -----");
                        System.out.println("1. Nombre");
                        System.out.println("2. Peso");
                        System.out.println("3. Raza");
                        System.out.println("4. Color");
                        System.out.println("5. Edad");
                        System.out.println("6. Atras");
                        System.out.print("Elige una opción: ");
                        int opcion4 = menu4.nextInt();
                        switch (opcion4) {
                            case 1://NOMBRE
                                Scanner modi1 = new Scanner (System.in);
                                System.out.println("Nombre mascota actual:"+ mascotaModi.getNombre());
                                System.out.println("Nuevo nombre de la mascota");
                                String nombreModi= modi1.nextLine();
                                mascotaModi.setNombre(nombreModi);
                                break;
                            case 2://PESO
                                Scanner modi2 = new Scanner (System.in);
                                System.out.println("Peso mascota actual:"+ mascotaModi.getPeso());
                                System.out.println("Nuevo peso de la mascota");
                                int pesoModi= modi2.nextInt();
                                mascotaModi.setPeso(pesoModi);
                                break;

                            case 3:// RAZA
                                Scanner modi3 = new Scanner (System.in);
                                System.out.println("Raza mascota actual:"+ mascotaModi.getRaza());
                                System.out.println("Nueva raza de la mascota");
                                String RazaModi= modi3.nextLine();
                                mascotaModi.setRaza(RazaModi);
                                break;
                            case 4:// COLOR

                                Scanner modi4 = new Scanner (System.in);
                                System.out.println("Color mascota actual:"+ mascotaModi.getColor());
                                System.out.println("Nuevo color de la mascota");
                                String ColorModi= modi4.nextLine();
                                mascotaModi.setRaza(ColorModi);
                                break;
                            case 5: //edad
                                Scanner modi5 = new Scanner (System.in);
                                System.out.println("Edad mascota actual:"+ mascotaModi.getEdad());
                                System.out.println("Nueva edad de la mascota");
                                int edadModi= modi5.nextInt();
                                mascotaModi.setPeso(edadModi);
                                break;
                            case 6:
                                System.out.println("Volviendo al menú principal...");
                                break;
                            default:
                                System.out.println("Opción no válida");
                        }
                    }while (option != 0);

                    break;
                default:
                    System.out.println("Opción no válida ❌");
            }
            System.out.println();
        } while (opcion != 0);

        sc.close();
    }
}







