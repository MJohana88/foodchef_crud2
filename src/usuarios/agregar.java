/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios;

import conexion.conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class agregar {
    public static void main(String[] args) {
        conexion con = new conexion();
        Connection cn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        String nombre = "pedro";
        String apellido = "lopez";
        String fecha_nacimiento = "1989-09-24";
        String email = "lopezq989@gmail.com";
        String telefono = "3156258652";
        String rol = "jefe_de_cocina";
        String contraseña = "2382828"; 

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            cn = con.getConection();

            String sql = "INSERT INTO usuarios (nombre, apellido, fecha_nacimiento, email, telefono, rol, contraseña) " +
                         "VALUES (?, ?, ?, ?, ?, ?, ?)";
            pst = cn.prepareStatement(sql);
            pst.setString(1, nombre);
            pst.setString(2, apellido);
            pst.setString(3, fecha_nacimiento);
            pst.setString(4, email);
            pst.setString(5, telefono);
            pst.setString(6, rol);
            pst.setString(7, contraseña);

            int filas = pst.executeUpdate();
            if (filas > 0) {
                System.out.println("✅ Usuario insertado correctamente.");
            }

            pst = cn.prepareStatement("SELECT * FROM usuarios");
            rs = pst.executeQuery();

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + ": " +
                    rs.getString("nombre") + " - " +
                    rs.getString("apellido") + " - " +
                    rs.getString("fecha_nacimiento") + " - " +
                    rs.getString("email") + " - " +
                    rs.getString("telefono") + " - " +
                    rs.getString("rol") + " - " +
                    rs.getString("contraseña")
                );
            }

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(agregar.class.getName()).log(Level.SEVERE, "❌ No se encontró el driver JDBC", ex);
        } catch (SQLException ex) {
            Logger.getLogger(agregar.class.getName()).log(Level.SEVERE, "❌ Error SQL", ex);
        } finally {
            try {
                if (rs != null) rs.close();
                if (pst != null) pst.close();
                if (cn != null) cn.close();
            } catch (SQLException ex) {
                Logger.getLogger(agregar.class.getName()).log(Level.SEVERE, "❌ Error al cerrar recursos", ex);
            }
        }
    }
}