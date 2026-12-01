package org.grupo_e.proyecto1_grupoe.data;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import org.grupo_e.proyecto1_grupoe.data.dto.FacturaDto;
import org.grupo_e.proyecto1_grupoe.logic.models.Factura;
import org.grupo_e.proyecto1_grupoe.logic.models.Producto;

import java.io.FileOutputStream;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class FacturaPDF {

    public void generarPDF(Factura factura) throws Exception {
        Document document = new Document();
        PdfWriter.getInstance(document, new FileOutputStream("Factura"+ factura.getId()+".pdf"));

        document.open();
        document.add(new Paragraph("Factura N°: " + factura.getNumeroFactura()));
        document.add(new Paragraph("Fecha: " + factura.getCreatedOn().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))));
        document.add(Chunk.NEWLINE);
        document.add(new Paragraph("Proveedor: " + factura.getProvedor().getNombre()));
        document.add(new Paragraph("Identificación: "+ factura.getProvedor().getCedula()));
        document.add(new Paragraph("Teléfono: "+ factura.getProvedor().getTelefono()));
        document.add(new Paragraph("Dirección: "+ factura.getProvedor().getDireccion()));
        document.add(new Paragraph("Correo Electrónico: "+ factura.getProvedor().getEmail()));
        document.add(Chunk.NEWLINE);

        document.add(new Paragraph("Cliente: " + factura.getCliente().getNombre()));
        document.add(new Paragraph("Identificación: "+ factura.getCliente().getCedula()));
        document.add(new Paragraph("Teléfono: "+ factura.getCliente().getTelefono()));
        document.add(new Paragraph("Dirección: "+ factura.getCliente().getDireccion()));
        document.add(new Paragraph("Correo Electrónico: "+ factura.getCliente().getEmail()));
        document.add(Chunk.NEWLINE);

        PdfPTable table = new PdfPTable(5);
        table.setWidthPercentage(100);
        table.setHorizontalAlignment(1);
        PdfPCell cantidadCell = new PdfPCell(new Phrase("Cantidad"));
        cantidadCell.setBackgroundColor(BaseColor.GRAY);
        PdfPCell productoCell = new PdfPCell(new Phrase("Producto"));
        productoCell.setBackgroundColor(BaseColor.GRAY);
        productoCell.setHorizontalAlignment(1);
        PdfPCell codigoCell = new PdfPCell(new Phrase("Código"));
        codigoCell.setHorizontalAlignment(1);
        codigoCell.setBackgroundColor(BaseColor.GRAY);
        PdfPCell descripcionCell = new PdfPCell(new Phrase("Descripcion"));
        descripcionCell.setHorizontalAlignment(1);
        descripcionCell.setBackgroundColor(BaseColor.GRAY);
        PdfPCell precioCell = new PdfPCell(new Phrase("Precio Unitario"));
        precioCell.setHorizontalAlignment(1);
        precioCell.setBackgroundColor(BaseColor.GRAY);
        table.addCell(cantidadCell);
        table.addCell(productoCell);
        table.addCell(codigoCell);
        table.addCell(descripcionCell);
        table.addCell(precioCell);

        List<Producto> productos = factura.getListProductos();
        for (Producto producto : productos) {
            table.addCell(String.valueOf(producto.getCantidad()));
            table.addCell(producto.getNombre());
            table.addCell(String.valueOf(producto.getCodigo()));
            table.addCell(producto.getDescripcion());
            table.addCell(String.valueOf(producto.getPrecio()));
        }

        document.add(table);
        Paragraph total = new Paragraph("Total a pagar: " + factura.total());
        total.setAlignment(2);
        document.add(total);
        document.close();
    }
}
