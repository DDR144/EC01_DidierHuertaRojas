/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.company.vo;

/**
 *
 * @author Didier
 */
public class VentaVo {
    private int idVenta;
    private String nombreAsesor;
    private String dniAsesor;
    private String codigoBicicleta;
    private String nombreBicicleta;
    private int stockBicicleta;

    public VentaVo() {
    }

    public VentaVo(int idVenta, String nombreAsesor, String dniAsesor, String codigoBicicleta, String nombreBicicleta, int stockBicicleta) {
        this.idVenta = idVenta;
        this.nombreAsesor = nombreAsesor;
        this.dniAsesor = dniAsesor;
        this.codigoBicicleta = codigoBicicleta;
        this.nombreBicicleta = nombreBicicleta;
        this.stockBicicleta = stockBicicleta;
    }

    public int getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(int idVenta) {
        this.idVenta = idVenta;
    }

    public String getNombreAsesor() {
        return nombreAsesor;
    }

    public void setNombreAsesor(String nombreAsesor) {
        this.nombreAsesor = nombreAsesor;
    }

    public String getDniAsesor() {
        return dniAsesor;
    }

    public void setDniAsesor(String dniAsesor) {
        this.dniAsesor = dniAsesor;
    }

    public String getCodigoBicicleta() {
        return codigoBicicleta;
    }

    public void setCodigoBicicleta(String codigoBicicleta) {
        this.codigoBicicleta = codigoBicicleta;
    }

    public String getNombreBicicleta() {
        return nombreBicicleta;
    }

    public void setNombreBicicleta(String nombreBicicleta) {
        this.nombreBicicleta = nombreBicicleta;
    }

    public int getStockBicicleta() {
        return stockBicicleta;
    }

    public void setStockBicicleta(int stockBicicleta) {
        this.stockBicicleta = stockBicicleta;
    }    
}
