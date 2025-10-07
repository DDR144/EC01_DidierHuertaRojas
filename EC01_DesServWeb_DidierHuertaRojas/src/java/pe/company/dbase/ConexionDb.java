/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.company.dbase;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author Didier
 */
public class ConexionDb {
    public static Connection getConexion() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
            String url = "jdbc:mysql://localhost/dbbicicleta?useSSL=false&useTimezone=true&serveTimezone=UTC";
            String usr = "root";
            String psw = "didier";
            con = DriverManager.getConnection(url, usr, psw);
        } catch (ClassNotFoundException e) {
            System.out.println("Error >>>>> Driver no instalado!!!" + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error >>>>> general: " + e.getMessage());
        }
        return con;
    }
}
