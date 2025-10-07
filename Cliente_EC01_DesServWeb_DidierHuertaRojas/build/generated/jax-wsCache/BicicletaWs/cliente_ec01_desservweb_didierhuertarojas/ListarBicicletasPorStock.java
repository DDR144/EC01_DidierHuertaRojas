
package cliente_ec01_desservweb_didierhuertarojas;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para listarBicicletasPorStock complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="listarBicicletasPorStock"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="stockMaximo" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "listarBicicletasPorStock", propOrder = {
    "stockMaximo"
})
public class ListarBicicletasPorStock {

    protected int stockMaximo;

    /**
     * Obtiene el valor de la propiedad stockMaximo.
     * 
     */
    public int getStockMaximo() {
        return stockMaximo;
    }

    /**
     * Define el valor de la propiedad stockMaximo.
     * 
     */
    public void setStockMaximo(int value) {
        this.stockMaximo = value;
    }

}
