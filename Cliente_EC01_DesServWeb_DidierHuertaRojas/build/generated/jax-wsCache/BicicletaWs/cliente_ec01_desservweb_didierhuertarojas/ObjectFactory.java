
package cliente_ec01_desservweb_didierhuertarojas;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the cliente_ec01_desservweb_didierhuertarojas package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _ListarBicicletasPorStock_QNAME = new QName("http://ws.company.pe/", "listarBicicletasPorStock");
    private final static QName _ListarBicicletasPorStockResponse_QNAME = new QName("http://ws.company.pe/", "listarBicicletasPorStockResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: cliente_ec01_desservweb_didierhuertarojas
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ListarBicicletasPorStock }
     * 
     */
    public ListarBicicletasPorStock createListarBicicletasPorStock() {
        return new ListarBicicletasPorStock();
    }

    /**
     * Create an instance of {@link ListarBicicletasPorStockResponse }
     * 
     */
    public ListarBicicletasPorStockResponse createListarBicicletasPorStockResponse() {
        return new ListarBicicletasPorStockResponse();
    }

    /**
     * Create an instance of {@link BicicletaVo }
     * 
     */
    public BicicletaVo createBicicletaVo() {
        return new BicicletaVo();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ListarBicicletasPorStock }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ListarBicicletasPorStock }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws.company.pe/", name = "listarBicicletasPorStock")
    public JAXBElement<ListarBicicletasPorStock> createListarBicicletasPorStock(ListarBicicletasPorStock value) {
        return new JAXBElement<ListarBicicletasPorStock>(_ListarBicicletasPorStock_QNAME, ListarBicicletasPorStock.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ListarBicicletasPorStockResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ListarBicicletasPorStockResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws.company.pe/", name = "listarBicicletasPorStockResponse")
    public JAXBElement<ListarBicicletasPorStockResponse> createListarBicicletasPorStockResponse(ListarBicicletasPorStockResponse value) {
        return new JAXBElement<ListarBicicletasPorStockResponse>(_ListarBicicletasPorStockResponse_QNAME, ListarBicicletasPorStockResponse.class, null, value);
    }

}
