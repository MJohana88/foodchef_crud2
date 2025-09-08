/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios;

import conexion.conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class eliminar {
    public static void main(String[] args) {
        conexion con = new conexion();
        Connection cn = null;
        PreparedStatement pst = null;

        int idusuarioeliminar = 1;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            cn = con.getConection();

            String sql = "DELETE FROM usuarios WHERE id = ?";
            pst = cn.prepareStatement(sql);
            pst.setInt(1, idusuarioeliminar);

            int filasAfectadas = pst.executeUpdate();

            if (filasAfectadas > 0) {
                System.out.println("✅ Usuario eliminado correctamente.");
            } else {
                System.out.println("⚠️ No se encontró ningún usuario con el ID especificado.");
            }

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(eliminarusuario.class.getName()).log(Level.SEVERE, "❌ No se encontró el driver JDBC", ex);
        } catch (SQLException ex) {
            Logger.getLogger(eliminarusuario.class.getName()).log(Level.SEVERE, "❌ Error SQL al eliminar usuario", ex);
        } finally {
            try {
                if (pst != null) pst.close();
                if (cn != null) cn.close();
            } catch (SQLException ex) {
                Logger.getLogger(eliminarusuario.class.getName()).log(Level.SEVERE, "❌ Error cerrando conexión", ex);
            }
        }
    }
}