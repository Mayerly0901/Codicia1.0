
package main;


import views.ClienteView;
import views.VendedorView;
import java.util.Scanner;

public class Main {
    
    public static void main(String[] args){        
        Scanner scanner = new Scanner (System.in);
        
        while(true){
            System.out.println("Seleciona una opcion");
            System.out.println("1. Menu cliente");
            System.out.println("2. Menu vendedor");
            System.out.println("3. Salir");
            
            int opcion = scanner.nextInt();
            
                if(opcion ==1){
                ClienteView clienteView =new ClienteView();
                clienteView.mostrarMenu();
                
           }else if(opcion == 2){
               VendedorView vendedorView =new VendedorView();
               vendedorView.mostrarMenu();
          
           }else if (opcion == 3){
                    System.out.println("Hasta Pronto");
                    break;
           }else{
                    System.out.println("Opcion no validad. Por favor, selecciona 1 o 2");
           }
        }
           scanner.close();
    }  
      
}
    

