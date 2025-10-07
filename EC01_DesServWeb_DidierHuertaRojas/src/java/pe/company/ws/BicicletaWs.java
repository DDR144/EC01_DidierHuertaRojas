/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/WebServices/WebService.java to edit this template
 */
package pe.company.ws;

import java.util.Collection;
import javax.jws.WebService;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import pe.company.dao.BicicletaDao;
import pe.company.vo.BicicletaVo;

/**
 *
 * @author Didier
 */
@WebService(serviceName = "BicicletaWs")
public class BicicletaWs {
    private BicicletaDao bicicletaDao = new BicicletaDao();

    /**
     * This is a sample web service operation
     */
    @WebMethod(operationName = "listarBicicletasPorStock")
    public Collection<BicicletaVo> listarBicicletasPorStock(@WebParam(name = "stockMaximo") int stockMaximo) {
        return bicicletaDao.findByStock(stockMaximo);
    }
}
