/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.company.vo;

/**
 *
 * @author Didier
 */
public class BicicletaVo {
    private int idBicicleta;
    private String codigo;
    private String nombreBicicleta;
    private int stock;

    public BicicletaVo() {
    }

    public BicicletaVo(int idBicicleta, String codigo, String nombreBicicleta, int stock) {
        this.idBicicleta = idBicicleta;
        this.codigo = codigo;
        this.nombreBicicleta = nombreBicicleta;
        this.stock = stock;
    }

    public int getIdBicicleta() {
        return idBicicleta;
    }

    public void setIdBicicleta(int idBicicleta) {
        this.idBicicleta = idBicicleta;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombreBicicleta() {
        return nombreBicicleta;
    }

    public void setNombreBicicleta(String nombreBicicleta) {
        this.nombreBicicleta = nombreBicicleta;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }    
}
