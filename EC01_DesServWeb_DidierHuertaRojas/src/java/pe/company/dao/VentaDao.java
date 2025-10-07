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
import pe.company.vo.VentaVo;

/**
 *
 * @author Didier
 */
public class VentaDao {
    private Connection conn;
    private PreparedStatement ps;
    private ResultSet rs;

    public VentaDao() {
    }
    
    public Collection<VentaVo> findAll() {
        List<VentaVo> list = new ArrayList<>();
        try {
            conn = ConexionDb.getConexion();
            ps = conn.prepareStatement("select v.idVenta as idVenta, "
                    + "a.nombre as nombreAsesor, a.dni as dniAsesor, "
                    + "b.codigoBici as codigoBicicleta, b.nombreBici as nombreBicicleta, "
                    + "b.stock as stockBicicleta "
                    + "from tb_venta as v "
                    + "inner join tb_asesor as a "
                    + "on v.idAsesor = a.idAsesor "
                    + "inner join tb_bicicleta as b "
                    + "on v.idBici = b.idBici");
            
            rs = ps.executeQuery();
            
            while (rs.next()) {
                VentaVo venta = new VentaVo();
                
                venta.setIdVenta(rs.getInt("idVenta"));
                venta.setNombreAsesor(rs.getString("nombreAsesor"));
                venta.setDniAsesor(rs.getString("dniAsesor"));
                venta.setCodigoBicicleta(rs.getString("codigoBicicleta"));
                venta.setNombreBicicleta(rs.getString("nombreBicicleta"));
                venta.setStockBicicleta(rs.getInt("stockBicicleta"));
                
                list.add(venta);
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
