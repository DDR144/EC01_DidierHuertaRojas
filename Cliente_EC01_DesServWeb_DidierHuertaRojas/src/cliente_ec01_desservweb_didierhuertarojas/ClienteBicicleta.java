/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cliente_ec01_desservweb_didierhuertarojas;

import java.util.List;
import java.util.Scanner;

/**
 *
 * @author Didier
 */
public class ClienteBicicleta {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        try {
            System.out.println("========================================");
            System.out.println("CONSUMIENDO SERVICIO WEB - EJERCICIO 2");
            System.out.println("========================================\n");
            
            System.out.print("Ingrese la cantidad de stock maximo: ");
            int stockMaximo = scanner.nextInt();
            
            System.out.println("\nBuscando bicicletas con stock <= " + stockMaximo + "...\n");
            
            cliente_ec01_desservweb_didierhuertarojas.BicicletaWs_Service service = new cliente_ec01_desservweb_didierhuertarojas.BicicletaWs_Service();
            cliente_ec01_desservweb_didierhuertarojas.BicicletaWs port = service.getBicicletaWsPort();
                        
            List<cliente_ec01_desservweb_didierhuertarojas.BicicletaVo> bicicletas = (List<cliente_ec01_desservweb_didierhuertarojas.BicicletaVo>) port.listarBicicletasPorStock(stockMaximo);
            
            System.out.println("TOTAL DE BICICLETAS ENCONTRADAS: " + bicicletas.size() + "\n");
            System.out.println("Cantidad de stock ingresado: " + stockMaximo);
            System.out.println("==============================================\n");
            
            if (bicicletas.isEmpty()) {
                System.out.println("No se encontraron bicicletas con stock <= " + stockMaximo);
            } else {
                System.out.println("+------------+---------------+------------------------+-------+");
                System.out.println("| ID Bici    | Codigo        | Nombre Bicicleta       | Stock |");
                System.out.println("+------------+---------------+------------------------+-------+");
                
                for (cliente_ec01_desservweb_didierhuertarojas.BicicletaVo bici : bicicletas) {
                    System.out.printf("| %-10d | %-13s | %-22s | %-5d |%n",
                        bici.getIdBicicleta(),
                        bici.getCodigo(),
                        bici.getNombreBicicleta(),
                        bici.getStock());
                }
                
                System.out.println("+------------+---------------+------------------------+-------+");
            }
            
            System.out.println("\n========================================");
            System.out.println("PROCESO COMPLETADO EXITOSAMENTE");
            System.out.println("========================================");
            
        } catch (Exception e) {
            System.err.println("Error al consumir el servicio web: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}
