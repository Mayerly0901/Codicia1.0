
package controllers;

import dao.VendedorDAO;
import java.util.List;
import models.Vendedor;


public class VendedorController {
    
    private VendedorDAO vendedorDAO;

    public VendedorController() {
        this.vendedorDAO = new VendedorDAO();
    }
    
    public void agregarVendedor(String nombre, String email, String telefono){
        Vendedor vendedor = new Vendedor(nombre, email, telefono);
        vendedorDAO.agregarVendedor(vendedor);
        System.out.println("Vendedor agregado con exito..."+ vendedor);
                
    }
    
    public List<Vendedor> obtenerVendedor(){
        return vendedorDAO.obtenerVendedor();
    }  
}
