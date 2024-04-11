package org.grupo_e.proyecto1_grupoe.data;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.grupo_e.proyecto1_grupoe.data.dto.FacturaDto;
import org.grupo_e.proyecto1_grupoe.logic.models.Cliente;
import org.grupo_e.proyecto1_grupoe.logic.models.Producto;
import org.grupo_e.proyecto1_grupoe.logic.models.Provedor;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import java.util.List;

//private long id;
//private long numeroFactura;
//private Provedor provedor;
//private Cliente cliente;
//private List<Productos> listProductos;
//private int cantidad;

//@CreationTimestamp
//private LocalDateTime createdOn;
public class FacturaXML {
    public void generateXML(FacturaDto factura) {
        try {
            DocumentBuilderFactory documentFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder docuBuilder = documentFactory.newDocumentBuilder();
            Document doc = docuBuilder.newDocument();

            Element root = doc.createElement("FacturacionElectronica");
            doc.appendChild(root);

            String dato;

            dato = String.valueOf(factura.getNumeroFactura());
            Element numFactura = doc.createElement("NumeroFactura");
            numFactura.appendChild(doc.createTextNode(dato));
            root.appendChild(numFactura);

            dato = String.valueOf(factura.getCreatedOn());
            Element fecha = doc.createElement("FechaEmision");
            fecha.appendChild(doc.createTextNode(dato));
            root.appendChild(fecha);

            Provedor provedor = factura.getProvedor();
            Element emisor = doc.createElement("Emisor");

            dato = provedor.getNombre();
            Element nombreP = doc.createElement("Nombre");
            nombreP.appendChild(doc.createTextNode(dato));
            emisor.appendChild(nombreP);

            dato = String.valueOf(provedor.getCedula());
            Element identificacion = doc.createElement("Identificacion");
            identificacion.appendChild(doc.createTextNode(dato));
            emisor.appendChild(identificacion);

            dato = provedor.getDireccion();
            Element direccion = doc.createElement("Direccion");
            direccion.appendChild(doc.createTextNode(dato));
            emisor.appendChild(direccion);

            dato = provedor.getEmail();
            Element email = doc.createElement("CorreoElectronico");
            email.appendChild(doc.createTextNode(dato));
            emisor.appendChild(email);

            dato = provedor.getTelefono();
            Element telefono = doc.createElement("NumeroTelefonico");
            telefono.appendChild(doc.createTextNode(dato));
            emisor.appendChild(telefono);

            dato = provedor.getActividadComercial();
            Element actividad = doc.createElement("ActividadComercial");
            actividad.appendChild(doc.createTextNode(dato));
            emisor.appendChild(actividad);

            root.appendChild(emisor);

            Cliente cliente = factura.getCliente();
            Element receptor = doc.createElement("Receptor");

            dato = String.valueOf(cliente.getId());
            Element codigoC = doc.createElement("CodigoCliente");
            codigoC.appendChild(doc.createTextNode(dato));
            receptor.appendChild(codigoC);

            dato = cliente.getNombre();
            Element nombreC = doc.createElement("Nombre");
            nombreC.appendChild(doc.createTextNode(dato));
            receptor.appendChild(nombreC);

            dato = String.valueOf(cliente.getCedula());
            Element identificacionC = doc.createElement("Identificacion");
            identificacionC.appendChild(doc.createTextNode(dato));
            receptor.appendChild(identificacionC);

            dato = cliente.getDireccion();
            Element direccionC = doc.createElement("Direccion");
            direccionC.appendChild(doc.createTextNode(dato));
            receptor.appendChild(direccionC);

            dato = cliente.getEmail();
            Element emailC = doc.createElement("CorreoElectronico");
            emailC.appendChild(doc.createTextNode(dato));
            receptor.appendChild(emailC);

            dato = cliente.getTelefono();
            Element telefonoC = doc.createElement("NumeroTelefonico");
            telefonoC.appendChild(doc.createTextNode(dato));
            receptor.appendChild(telefonoC);

            root.appendChild(receptor);

            List<Producto> list = factura.getListProductos();
            Element listDoc = doc.createElement("ListaProductos");

            Element productoDoc;
            for (Producto value : list) {
                productoDoc = doc.createElement("Producto");
                listDoc.appendChild(productoDoc);

                dato = value.getCodigo();
                Element codigoProducto = doc.createElement("Codigo");
                codigoProducto.appendChild(doc.createTextNode(dato));
                productoDoc.appendChild(codigoProducto);

                dato = value.getNombre();
                Element nombreProducto = doc.createElement("Nombre");
                nombreProducto.appendChild(doc.createTextNode(dato));
                productoDoc.appendChild(nombreProducto);

                dato = value.getDescripcion();
                Element descripcion = doc.createElement("Descripcion");
                descripcion.appendChild(doc.createTextNode(dato));
                productoDoc.appendChild(descripcion);

                dato = String.valueOf(value.getPrecio());
                Element precio = doc.createElement("Precio");
                precio.appendChild(doc.createTextNode(dato));
                productoDoc.appendChild(precio);
            }

            root.appendChild(listDoc);




        } catch (ParserConfigurationException pce) {
            System.out.println(pce.getMessage());
        }
    }
}