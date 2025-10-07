/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cliente_ec01_desservweb_didierhuertarojas;

import java.util.List;

/**
 *
 * @author Didier
 */
public class ClienteVenta {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try {
            System.out.println("========================================");
            System.out.println("CONSUMIENDO SERVICIO WEB - EJERCICIO 1");
            System.out.println("========================================\n");
                        
            cliente_ec01_desservweb_didierhuertarojas.VentaWs_Service service = new cliente_ec01_desservweb_didierhuertarojas.VentaWs_Service();
            cliente_ec01_desservweb_didierhuertarojas.VentaWs port = service.getVentaWsPort();
                       
            List<cliente_ec01_desservweb_didierhuertarojas.VentaVo> ventas = (List<cliente_ec01_desservweb_didierhuertarojas.VentaVo>) port.listarTodasVentas("");
            
            System.out.println("TOTAL DE VENTAS: " + ventas.size() + "\n");
            System.out.println("LISTADO DE VENTAS:");
            System.out.println("==================\n");
            
            for (cliente_ec01_desservweb_didierhuertarojas.VentaVo venta : ventas) {
                System.out.println("+-------------------------------------------------");
                System.out.println("| ID Venta: " + venta.getIdVenta());
                System.out.println("| Nombre Asesor: " + venta.getNombreAsesor());
                System.out.println("| DNI Asesor: " + venta.getDniAsesor());
                System.out.println("| Código Bicicleta: " + venta.getCodigoBicicleta());
                System.out.println("| Nombre Bicicleta: " + venta.getNombreBicicleta());
                System.out.println("| Stock Bicicleta: " + venta.getStockBicicleta());
                System.out.println("+-------------------------------------------------\n");
            }
            
            System.out.println("========================================");
            System.out.println("PROCESO COMPLETADO EXITOSAMENTE");
            System.out.println("========================================");
            
        } catch (Exception e) {
            System.err.println("Error al consumir el servicio web: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
