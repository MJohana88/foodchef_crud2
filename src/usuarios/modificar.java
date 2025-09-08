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

public class modificar {
    public static void main(String[] args) {
        conexion con = new conexion();
        Connection cn = null;
        PreparedStatement pst = null;

       int idUsuario = 1;

        String nuevoNombre = "julian actualizado";
        String nuevoApellido = "vega modificado";
        String nuevaFechaNacimiento = "1995-08-10";
        String nuevoEmail = "pedro.actualizado@gmail.com";
        String nuevoTelefono = "3001234567";
        String nuevoRol = "chef";
        String nuevaContraseña = "nueva123";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            cn = con.getConection();

            String sql = "UPDATE usuarios SET nombre = ?, apellido = ?, fecha_nacimiento = ?, email = ?, telefono = ?, rol = ?, contraseña = ? WHERE id = ?";
            pst = cn.prepareStatement(sql);

            pst.setString(1, nuevoNombre);
            pst.setString(2, nuevoApellido);
            pst.setString(3, nuevaFechaNacimiento);
            pst.setString(4, nuevoEmail);
            pst.setString(5, nuevoTelefono);
            pst.setString(6, nuevoRol);
            pst.setString(7, nuevaContraseña);
            pst.setInt(8, idUsuario);

            int filas = pst.executeUpdate();

            if (filas > 0) {
                System.out.println("✅ Usuario modificado correctamente.");
            } else {
                System.out.println("⚠️ No se encontró un usuario con ese ID.");
            }

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(modificar.class.getName()).log(Level.SEVERE, "❌ No se encontró el driver JDBC", ex);
        } catch (SQLException ex) {
            Logger.getLogger(modificar.class.getName()).log(Level.SEVERE, "❌ Error SQL al modificar usuario", ex);
} finally {
            try {
                if (pst != null) pst.close();
                if (cn != null) cn.close();
            } catch (SQLException ex) {
                Logger.getLogger(modificar.class.getName()).log(Level.SEVERE, "❌ Error cerrando recursos", ex);
            }
        }   
    }
}