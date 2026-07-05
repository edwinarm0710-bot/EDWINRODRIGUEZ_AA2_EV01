
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("🚀 === INICIANDO PRUEBAS DEL CRUD COMPLETO PARA CJBAKEGO ===");
        
        // 1. Instanciamos el DAO para tener acceso a los métodos
        ProductoDAO prodDAO = new ProductoDAO();
        
        // ---- OPERACIÓN 1: INSERTAR (REGISTRAR) ----
        System.out.println("\n🥖 1. Probando Inserción...");
        Producto nuevoPan = new Producto(0, "Pastel de Gloria", 3000.0, 30);
        boolean insertado = prodDAO.registrarProducto(nuevoPan);
        if (insertado) {
            System.out.println("✅ ¡Producto registrado exitosamente!");
        }
        
        // ---- OPERACIÓN 2: CONSULTAR (LISTAR) ----
        System.out.println("\n📋 2. Probando Consulta (Listar todo)...");
        List<Producto> lista = prodDAO.listarProductos();
        for (Producto p : lista) {
            System.out.println("🆔 ID: " + p.getIdProducto() + " | 🥖 " + p.getNombre() + " | 💰 $" + p.getPrecio() + " | 📦 Stock: " + p.getStock());
        }
        
        // ---- OPERACIÓN 3: ACTUALIZAR ----
        if (!lista.isEmpty()) {
            System.out.println("\n🔄 3. Probando Actualización...");
            // Tomamos el primer producto que encontremos en la base de datos para modificarlo
            Producto productoAEditar = lista.get(0); 
            productoAEditar.setNombre(productoAEditar.getNombre() + " (Modificado)");
            productoAEditar.setPrecio(productoAEditar.getPrecio() + 500); // Le subimos 500 pesos
            
            boolean actualizado = prodDAO.actualizarProducto(productoAEditar);
            if (actualizado) {
                System.out.println("✅ ¡Producto actualizado con éxito en MySQL!");
            }
        }
        
        // ---- OPERACIÓN 4: ELIMINAR ----
        // NOTA: Para no borrar todo de golpe, dejamos el código listo. 
        // Si quieres probarlo de una vez, cambia el 'false' por 'true' abajo.
        boolean probarEliminar = false; 
        if (probarEliminar && !lista.isEmpty()) {
            System.out.println("\n❌ 4. Probando Eliminación...");
            int idABorrar = lista.get(lista.size() - 1).getIdProducto(); // Borra el último de la lista
            boolean eliminado = prodDAO.eliminarProducto(idABorrar);
            if (eliminado) {
                System.out.println("✅ ¡Producto con ID " + idABorrar + " eliminado correctamente!");
            }
        }
        
        System.out.println("\n🏁 === PRUEBAS FINALIZADAS EN CJBAKEGO ===");
    }
}