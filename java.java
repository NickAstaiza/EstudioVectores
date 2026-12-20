import java.util.Scanner;

public class java{

    public static void main(String[] args) {
        int [] precio = new int[3];
        pedirprecio(precio);
        System.out.println("DATOS INGRESADOS:");
        llenar(precio);
        sumar(precio);
        mayor(precio);
        menor(precio);
        
    }
    public static void pedirprecio(int []precio){
        Scanner scanner = new Scanner(System.in);
        for(int i = 0; i < precio.length; i++){
            System.out.println("Ingrese el precio del producto " );
            precio[i]= scanner.nextInt();

        }

    }
    public static void llenar(int [] precio){

        for(int i = 0; i < precio.length; i++){
             System.out.print("\n" +precio[i]); 
        }
        System.out.println();
    }

    public static void sumar (int [] precio){
        int suma =0;
        for(int i= 0; i < precio.length; i++){
            suma = suma + precio[i];
        }
        System.out.println("La suma es: " + suma);
    }
    public static void mayor(int [] precio){
        int mayor = 0;
        for (int i = 0;  i < precio.length ; i++)
        if (precio[i] > mayor){
            mayor = precio[i];
        }
        System.out.println("El compra mayor es: " + mayor);
    }  

    public static  void menor (int [] precio){
        int menor = 0; 
        menor = precio[0];
        for(int i=0; i < precio.length ; i++){
            if(precio[i] < menor);
            menor = precio[0];
        }
        System.out.println("la compra menor es: " + menor);   
    }
}