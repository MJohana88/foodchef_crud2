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

public class consultar{
    public static void main(String[] args) {
        conexion con = new conexion();
        Connection cn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            cn = con.getConection();

            String sql = "SELECT * FROM usuarios";
            pst = cn.prepareStatement(sql);
            rs = pst.executeQuery();

            System.out.println("Lista de usuarios:");
            System.out.println("-----------------------------------------------");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + ": " +
                    rs.getString("nombre") + " " +
                    rs.getString("apellido") + " | " +
                    rs.getDate("fecha_nacimiento") + " | " +
                    rs.getString("email") + " | " +
                    rs.getString("telefono") + " | " +
                    rs.getString("rol") + " | " +
                    rs.getString("contraseña")
                );
            }

        } catch (ClassNotFoundException e) {
            System.out.println("❌ Error: Driver JDBC no encontrado.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("❌ Error SQL al consultar usuarios.");
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (pst != null) pst.close();
                if (cn != null) cn.close();
            } catch (SQLException e) {
                System.out.println("❌ Error cerrando recursos.");
                e.printStackTrace();
            }
        }
    }
}

