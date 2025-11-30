
package dao;

import config.DatabaseConnection;
import models.Vendedor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class VendedorDAO {

    public void agregarVendedor(Vendedor vendedor) {
        String sql = "INSERT INTO Vendedor (nombre, email, telefono) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, vendedor.getNombre());
            stmt.setString(2, vendedor.getEmail());
            stmt.setString(3, vendedor.getTelefono());
           

            int filasAfectadas = stmt.executeUpdate();
            if (filasAfectadas > 0) {
                try (ResultSet generateKeys = stmt.getGeneratedKeys()) {
                    if (generateKeys.next()) {
                        vendedor.setId(generateKeys.getInt(1));
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al agregar vendedor:" + e.getMessage());
        }

    }

    public List<Vendedor> obtenerVendedor() {
        List<Vendedor> vendedores = new ArrayList<>();
        String sql = "SELECT * FROM clientes";
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Vendedor vendedor = new Vendedor(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("email"),
                        rs.getString("telefono"),
                                            
                );
                vendedores.add(vendedor);

            }

        } catch (SQLException e) {
            System.out.println("Error al obtener vendedor:" + e.getMessage());
        }
        return vendedores;

    }
}

