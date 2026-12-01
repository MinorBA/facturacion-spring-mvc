package org.grupo_e.proyecto1_grupoe;

import org.apache.catalina.mapper.Mapper;
import org.grupo_e.proyecto1_grupoe.data.FacturaPDF;
import org.grupo_e.proyecto1_grupoe.data.FacturaXML;
import org.grupo_e.proyecto1_grupoe.data.dto.FacturaDto;
import org.grupo_e.proyecto1_grupoe.data.mapper.FacturaMapper;
import org.grupo_e.proyecto1_grupoe.logic.models.*;
import org.springframework.boot.SpringApplication;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class main {
    public static void main(String[] args) throws Exception {
        LocalDateTime time = LocalDateTime.now();
        UserEntity user = new UserEntity();
        List<Producto> list = new ArrayList<>();
        List<Cliente> listC = new ArrayList<>();
        List<Factura> listF = new ArrayList<>();
        Provedor provedor = new Provedor(1,1,"paco","1111-1111","coronado","paco@","vender", user,list, listC,listF);
        Producto pro = new Producto(1,"1","manzana","esto es una manzana",450.00,2,provedor);
        Producto pro1 = new Producto(2,"2","tomate","esto es un tomate",750.00,1,provedor);
        list.add(pro);
        list.add(pro1);
        Cliente cliente = new Cliente(1,1,"carlos","2222-22220","alajue","carlo@",provedor);
        FacturaDto facturaDto = new FacturaDto(1,1,provedor,cliente,list,time);
        Factura factura = FacturaMapper.mapToFactura(facturaDto);
        FacturaPDF pdf = new FacturaPDF();
        pdf.generarPDF(factura);

        FacturaXML xml = new FacturaXML();
        xml.generateXML(factura);
    }
}
