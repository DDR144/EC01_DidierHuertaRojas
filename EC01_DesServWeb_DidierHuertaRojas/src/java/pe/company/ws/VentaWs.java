/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/WebServices/WebService.java to edit this template
 */
package pe.company.ws;

import java.util.Collection;
import javax.jws.WebService;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import pe.company.dao.VentaDao;
import pe.company.vo.VentaVo;

/**
 *
 * @author Didier
 */
@WebService(serviceName = "VentaWs")
public class VentaWs {
    private VentaDao ventaDao = new VentaDao();

    /**
     * This is a sample web service operation
     */
    @WebMethod(operationName = "listarTodasVentas")
    public Collection<VentaVo> listarTodasVentas(@WebParam(name = "codigo") String codigo) {
        return ventaDao.findAll();
    }
}
