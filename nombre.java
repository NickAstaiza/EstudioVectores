import java.util.Scanner;

public class nombre {
    public static void main(String[] args) {
        String [] nombre = new String[5];
        
        pedirNombre(nombre);

        System.out.println("los nombres ingresados son: ");
        mostrarNombre(nombre);

        System.out.println("MAYUSCULAS");
        mayusculas(nombre);
    }
    public static void pedirNombre(String [] nombre) {
       Scanner scanner = new Scanner (System.in);
       for(int i=0; i < nombre.length; i++){

           System.out.println("Digite Nombre " + (i + 1) + ":");
           nombre[i] = scanner.nextLine();
       }
    }
    
    public static void mostrarNombre(String[] nombre) {
        for(int i =0; i < nombre.length; i++){
            System.out.println((i + 1)+ "." + nombre[i]);
        }
    }
    public static void mayusculas(String[] nombre) {
         for (int i = 0; i < nombre.length; i++) {
         System.out.println((i+1) + "." +nombre[i].toUpperCase());
        }
    }
    
}
