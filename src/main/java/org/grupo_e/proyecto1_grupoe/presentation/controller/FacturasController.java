package org.grupo_e.proyecto1_grupoe.presentation.controller;

import jakarta.validation.Valid;
import org.grupo_e.proyecto1_grupoe.data.FacturaPDF;
import org.grupo_e.proyecto1_grupoe.data.FacturaXML;
import org.grupo_e.proyecto1_grupoe.data.dto.FacturaDto;
import org.grupo_e.proyecto1_grupoe.data.dto.ProvedorDto;
import org.grupo_e.proyecto1_grupoe.data.mapper.FacturaMapper;
import org.grupo_e.proyecto1_grupoe.data.mapper.ProvedorMapper;
import org.grupo_e.proyecto1_grupoe.data.service.FacturaService;
import org.grupo_e.proyecto1_grupoe.data.service.ProvedorService;
import org.grupo_e.proyecto1_grupoe.data.service.UserService;
import org.grupo_e.proyecto1_grupoe.logic.models.*;
import org.grupo_e.proyecto1_grupoe.logic.security.SecurityUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;

@Controller
public class FacturasController {
    private FacturaService facturaService;
    private UserService userService;
    private ProvedorService provedorService;

    @Autowired
    public FacturasController(FacturaService facturaService, UserService userService, ProvedorService provedorService) {
        this.facturaService = facturaService;
        this.userService = userService;
        this.provedorService = provedorService;
    }

    @GetMapping("/factura")
    public String listFacturas(Model model){
        UserEntity user = new UserEntity();
        List<FacturaDto> facturaDtos = facturaService.findAllFactura();
        String username = SecurityUtil.getSessionUser();
        if(username!=null){
            user = userService.findByUsername(username);
            model.addAttribute("user", user);
        }
        model.addAttribute("user", user);
        model.addAttribute("factura", facturaDtos);
        return "presentation/facturas-list";
    }

    @GetMapping("/factura/provedor/{provedorId}")
    public String listFacturasDelProvedor(@PathVariable("provedorId") Long provedorId, Model model) {
        ProvedorDto provedor = provedorService.findProvedorById(provedorId);
        model.addAttribute("provedorNombre", provedor.getNombre());
        model.addAttribute("factura", facturaService.findFacturasByProvedor(provedorId));
        return "presentation/facturas-list";
    }

    @GetMapping("/factura/new/{provedorId}")
    public String createFacturaForm(@PathVariable("provedorId") Long provedorId, Model model) {
        FacturaDto factura = new FacturaDto();
        ProvedorDto provedor = provedorService.findProvedorById(provedorId);
        model.addAttribute("provedor", provedor);
        model.addAttribute("factura", factura);

        return "presentation/factura-create";
    }


    @PostMapping("/factura/{provedorId}")
    public String createFactura(@PathVariable("provedorId") Long provedorId, @Valid @ModelAttribute("factura")
    FacturaDto facturaDto, BindingResult result, Model model) throws Exception {
        if(result.hasErrors()) {
            // Cargar clientes y productos de nuevo, ya que se va a retornar la vista por errores de validación
            ProvedorDto provedor = provedorService.findProvedorById(provedorId);
            model.addAttribute("provedor", provedor);
            return "presentation/factura-create";
        }
        ProvedorDto provedorDto = provedorService.findProvedorById(provedorId);
        Provedor provedor = ProvedorMapper.maptoProvedor(provedorDto);
        facturaDto.setProvedor(provedor);
        facturaDto.setCreatedOn(LocalDateTime.now());
        // Se guarda primero para que la factura tenga su id real (se usa en el nombre de los archivos)
        Factura factura = facturaService.saveFactura(facturaDto);
        FacturaPDF pdf = new FacturaPDF();
        pdf.generarPDF(factura);

        FacturaXML xml = new FacturaXML();
        xml.generateXML(factura);
        return "redirect:/factura/pdf/" + factura.getId();
    }

    // Muestra el PDF de la factura directamente en el navegador
    @GetMapping("/factura/pdf/{facturaId}")
    public ResponseEntity<byte[]> verPdf(@PathVariable("facturaId") Long facturaId) throws IOException {
        Path archivo = Paths.get("Factura" + facturaId + ".pdf");
        if (!Files.exists(archivo)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"Factura" + facturaId + ".pdf\"")
                .body(Files.readAllBytes(archivo));
    }


    @GetMapping("/factura/delete/{facturaId}")
    public String deleteFactura(@PathVariable("facturaId") Long facturaId) throws IOException {
        FacturaDto factura = facturaService.findFacturaById(facturaId);
        long provedorId = factura.getProvedor().getId();
        facturaService.deleteFactura(facturaId);
        // También se eliminan los archivos generados de esa factura
        Files.deleteIfExists(Paths.get("Factura" + facturaId + ".pdf"));
        Files.deleteIfExists(Paths.get("factura" + facturaId + ".xml"));
        return "redirect:/factura/provedor/" + provedorId;
    }

    @GetMapping("/factura/view/{facturaId}")
    public String showFactura(@PathVariable("facturaId") Long facturaId, Model model) {
        UserEntity user = new UserEntity();
        FacturaDto factura = facturaService.findFacturaById(facturaId);
        String username = SecurityUtil.getSessionUser();
        if(username != null) {
            user = userService.findByUsername(username);
            model.addAttribute("user", user);
        }
        model.addAttribute("factura", factura);
        return "presentation/factura-view";
    }

}
