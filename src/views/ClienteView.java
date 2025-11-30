
package views;

/**
 *
 * @author juanj
 */
import controllers.ClienteController;
import java.util.List;
import models.Cliente;
import java.util.Scanner;

public class ClienteView {
    private ClienteController clienteController;
    private Scanner entrada;

    public ClienteView() {
        this.clienteController = new ClienteController();
        this.entrada = new Scanner(System.in);
    }
    
    public void mostrarMenu(){
        int opcion;
        do{
            System.out.println("BIENVENIDO A CODICIA");
            System.out.println("/n ** MENU CLIENTES **");
            System.out.println("1. Agregar Cliente");
            System.out.println("2. Mostrar Clientes");
            System.out.println("3. Salir");
            System.out.println("Seleccione una opcion ");
            opcion = entrada.nextInt();
            
            entrada.nextLine();
            
            switch(opcion){
                case 1:
                    agregarCliente();
                    break;
                    
                case 2:
                    mostrarCliente();
                    break;    
                    
                case 3:
                    System.out.println("Opcion Invalida!!!");;
                    
            }
        }while(opcion !=3);
    }
    
    public void agregarCliente(){
        System.out.println("AGREGAR CLIENTE: ");
        System.out.println("AGREGAR NOMBRE: ");
        String nombre = entrada.nextLine();
        System.out.println("AGREGAR EMAIL: ");
        String email = entrada.nextLine();
        System.out.println("AGREGAR DIRECCION: ");
        String direccion = entrada.nextLine();
        System.out.println("AGREGAR TELEFONO: ");
        String telefono = entrada.nextLine();
        
        clienteController.agregarCliente(nombre, email, telefono, direccion);
        System.out.println("Cliente agragado con exito");
    }
    
    private void mostrarCliente(){
        System.out.println("/*n ==  Lista de Clientes====");
        List<Cliente> clientes = clienteController.obtenerCliente();
        if(clientes.isEmpty()){
            System.out.println("No hay clientes registrados");
        }else{
            for(Cliente cliente:clientes){
                System.out.println(cliente);
            }
        }
            
        }
      
    }