package views;

/**
 *
 * @author juanj
 */
import controllers.VendedorController;
import java.util.List;
import models.Vendedor;
import java.util.Scanner;

public class VendedorView {

    public VendedorController vendedorController;
    public Scanner entrada;

    public VendedorView() {
        this.vendedorController = new VendedorController();
        this.entrada = new Scanner(System.in);
    }

    public void mostrarMenu() {
        int opcion;
        do {
            System.out.println("**BIENVENIDO A CODICIA**");
            System.out.println("** MENU VENDEDORESS **");
            System.out.println("1. Agregar vendedores");
            System.out.println("2. Mostrar vendedores");
            System.out.println("3. Salir");
            System.out.println("Seleccione una opcion ");
            opcion = entrada.nextInt();

            entrada.nextLine();

            switch (opcion) {
                case 1:
                    agregarVendedor();
                    break;

                case 2:
                    mostrarVendedor();
                    break;

                case 3:
                    System.out.println("Opcion Invalida!!!");
                    ;

                default:
                    System.out.println("Opcion invalida");

            }
        } while (opcion != 3);
    }

    public void agregarVendedor() {
        System.out.println("AGREGAR VENDEDOR: ");
        System.out.println("AGREGAR NOMBRE: ");
        String nombre = entrada.nextLine();
        System.out.println("AGREGAR TELEFONO: ");
        String telefono = entrada.nextLine();
        System.out.println("AGREGAR EMAIL: ");
        String email = entrada.nextLine();

        vendedorController.agregarVendedor(nombre, telefono, email);
        System.out.println("Vendedor agregado con exito");
    }

    private void mostrarVendedor() {
        System.out.println("/*n ==  Lista de Vendedor====");
        List<Vendedor> vendedores = vendedorController.obtenerVendedor();
        if (vendedores.isEmpty()) {
            System.out.println("No hay vendedores registrados");
        } else {
            for (Vendedor vendedor: vendedores) {
                System.out.println(vendedores);
            }
        }

    }

}
