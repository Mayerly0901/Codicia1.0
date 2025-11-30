
package models;


public class Vendedor extends BaseModel {
    ;

    public Vendedor(int id, String nombre, String email, String telefono) {
        super(id, nombre, email, telefono);
    }

    public Vendedor(String nombre, String email, String telefono) {
        super(nombre, email, telefono);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

       

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Vendedor{");
        sb.append('}');
        return sb.toString();
    }
    
    

        
    

   
}

    