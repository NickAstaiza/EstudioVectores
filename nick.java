import java.util.Scanner;

public class nick {
    public static void main(String[] args) {
        int [] numero =new  int [4];

        pedirNombres(numero);
        System.out.println("el arreglo es: ");
        mostrarArreglo(numero);
        sumar(numero);
        par(numero);
        mayor(numero);
        menor(numero);
        promedio(numero);
        
    }
    public static void pedirNombres(int[] numero) {
        Scanner scanner = new Scanner (System.in);
       for( int i=0;   i < numero.length; i++ ){
        System.out.println("digite un numero: ");
        numero[i] = scanner.nextInt();
       }
        
    }
    public static void  mostrarArreglo(int[] numero) {
        for (int i=0; i< numero.length; i++){ 
            System.out.println(numero[i]);
            
        }
        
    }
    public static void sumar(int [] numero) {
        int suma = 0;
        for (int i=0; i< numero.length; i++) {
            suma = suma + numero[i];
        }
        System.out.println("la suma es: " + suma);
    }

    public static void par(int [] numero) {
        for (int i =0; i< numero.length; i++){
            if (numero[i] %2 ==0) {
                System.out.println("numero par: " + numero[i]);
                
            } else {
                System.out.println("numero impar : " + numero[i]);
                
            }
        }
        
    }

    public static void mayor( int [] numero) {
        int mayor = 0;
        for(int i=0; i < numero.length; i++){
            if (numero[i]> mayor) {
                mayor = numero[i];
                
            }
       
        }
             System.out.println("el numer mayor es: " + mayor);
            
    }
    public static void menor(int [] numero) {
       int menor = 0;
        menor = numero[0];
        for (int i=0; i < numero.length; i++){
            if (numero[i] < menor) {
                menor = numero[i];
                
            }

        }
        System.out.println("el numero menor es: " +menor);

        
    }
   public static void promedio(int[] numero) {
        double suma = 0;                          
        for (int i = 0; i < numero.length; i++) {
            suma = suma + numero[i];                 
        }
        double promedio = suma / numero.length;  
        System.out.println("el promedio es: " + promedio);
    }

    
}
