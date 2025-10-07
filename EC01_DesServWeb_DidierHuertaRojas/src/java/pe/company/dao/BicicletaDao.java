/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.company.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import pe.company.dbase.ConexionDb;
import pe.company.vo.BicicletaVo;

/**
 *
 * @author Didier
 */
public class BicicletaDao {
    private Connection conn;
    private PreparedStatement ps;
    private ResultSet rs;

    public BicicletaDao() {
    }
    
    public Collection<BicicletaVo> findByStock(int stockMaximo) {
        List<BicicletaVo> list = new ArrayList<>();
        try {
            conn = ConexionDb.getConexion();
            ps = conn.prepareStatement("select idBici as idBicicleta, "
                    + "codigoBici as codigo, "
                    + "nombreBici as nombreBicicleta, "
                    + "stock "
                    + "from tb_bicicleta "
                    + "where stock <= ? "
                    + "order by stock asc");
            
            ps.setInt(1, stockMaximo);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                BicicletaVo bicicleta = new BicicletaVo();
                
                bicicleta.setIdBicicleta(rs.getInt("idBicicleta"));
                bicicleta.setCodigo(rs.getString("codigo"));
                bicicleta.setNombreBicicleta(rs.getString("nombreBicicleta"));
                bicicleta.setStock(rs.getInt("stock"));
                
                list.add(bicicleta);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return list;
    }
}
