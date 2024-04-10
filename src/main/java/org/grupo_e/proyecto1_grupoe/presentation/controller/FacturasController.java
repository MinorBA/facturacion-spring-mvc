package org.grupo_e.proyecto1_grupoe.presentation.controller;

import jakarta.validation.Valid;
import org.grupo_e.proyecto1_grupoe.data.dto.FacturaDto;
import org.grupo_e.proyecto1_grupoe.data.service.FacturaService;
import org.grupo_e.proyecto1_grupoe.data.service.UserService;
import org.grupo_e.proyecto1_grupoe.logic.models.Factura;
import org.grupo_e.proyecto1_grupoe.logic.models.UserEntity;
import org.grupo_e.proyecto1_grupoe.logic.security.SecurityUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class FacturasController {
    private FacturaService facturaService;
    private UserService userService;

    @Autowired
    public FacturasController(FacturaService facturaService, UserService userService) {
        this.facturaService = facturaService;
        this.userService = userService;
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

    @GetMapping("/facturas/new") //el cliente debo elegirlo, en cambio el provedor es el actual
    public String createFacturaForm(@PathVariable("provedorId") Long provedorId, Model model){
        Factura factura = new Factura();
        model.addAttribute("provedorId", provedorId);
        model.addAttribute("factura", factura);
        return "presentation/factura-create";
    }

    @PostMapping("/factura/new")
    public String createFactura(@PathVariable("provedorId") Long provedorId, @PathVariable("clienteId") Long clienteId,  @Valid @ModelAttribute("factura") FacturaDto facturaDto, BindingResult result, Model model){
        if(result.hasErrors()){
            model.addAttribute("factura", facturaDto);
            return "presentation/factura-create";
        }
        facturaService.saveFactura(provedorId,clienteId,facturaDto);
        return "redirect:presentation/";//aquí se podria devolver a la lista de facturas "/facturas" o a la edicion de provedores
    }

    @GetMapping("/factura/{facturarId}/delete")
    public String deleteFactura(@PathVariable("facturaId") Long facturaId) {
        facturaService.deleteFactura(facturaId);
        return "redirect:presentation/factura";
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

    //NO SE CREO UN METODO EDIT PORQUE NO ES NECESARIO

}
