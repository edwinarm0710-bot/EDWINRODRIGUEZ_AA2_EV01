import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    // 1. MÉTODO PARA INSERTAR (REGISTRAR)
    public boolean registrarProducto(Producto prod) {
        String sql = "INSERT INTO producto (nombre, precio, stock) VALUES (?, ?, ?)";
        
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, prod.getNombre());
            ps.setDouble(2, prod.getPrecio());
            ps.setInt(3, prod.getStock());
            
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.out.println("⚠️ Error al registrar el producto: " + e.getMessage());
            return false;
        }
    }

    // 2. MÉTODO PARA CONSULTAR (LISTAR TODOS LOS PRODUCTOS)
    public List<Producto> listarProductos() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM producto";
        
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Producto prod = new Producto();
                prod.setIdProducto(rs.getInt("idProducto"));
                prod.setNombre(rs.getString("nombre"));
                prod.setPrecio(rs.getDouble("precio"));
                prod.setStock(rs.getInt("stock"));
                lista.add(prod);
            }
        } catch (SQLException e) {
            System.out.println("⚠️ Error al listar productos: " + e.getMessage());
        }
        return lista;
    }

    // 3. MÉTODO PARA ACTUALIZAR UN PRODUCTO EXISTENTE
    public boolean actualizarProducto(Producto prod) {
        String sql = "UPDATE producto SET nombre = ?, precio = ?, stock = ? WHERE idProducto = ?";
        
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, prod.getNombre());
            ps.setDouble(2, prod.getPrecio());
            ps.setInt(3, prod.getStock());
            ps.setInt(4, prod.getIdProducto());
            
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.out.println("⚠️ Error al actualizar producto: " + e.getMessage());
            return false;
        }
    }

    // 4. MÉTODO PARA ELIMINAR UN PRODUCTO POR SU ID
    public boolean eliminarProducto(int id) {
        String sql = "DELETE FROM producto WHERE idProducto = ?";
        
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.out.println("⚠️ Error al eliminar producto: " + e.getMessage());
            return false;
        }
    }
}