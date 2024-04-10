package org.grupo_e.proyecto1_grupoe.presentation.controller;

import jakarta.validation.Valid;
import org.grupo_e.proyecto1_grupoe.data.dto.ProductosDto;
import org.grupo_e.proyecto1_grupoe.data.service.ProductosService;
import org.grupo_e.proyecto1_grupoe.data.service.ProvedorService;
import org.grupo_e.proyecto1_grupoe.data.service.UserService;
import org.grupo_e.proyecto1_grupoe.logic.models.Productos;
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
public class ProductosController {
    private ProductosService productosService;
    //private ProvedorService provedorService;
    private UserService userService;

    @Autowired
    public ProductosController(ProductosService productosService, UserService userService) {
        this.productosService = productosService;
        this.userService = userService;
    }

    @GetMapping("/productos")
    public String listProductos(Model model){
        UserEntity user = new UserEntity();
        List<ProductosDto> productosDtos = productosService.findAllProductos();
        String username = SecurityUtil.getSessionUser();
        if(username!=null){
            user = userService.findByUsername(username);
            model.addAttribute("user", user);
        }
        model.addAttribute("user", user);
        model.addAttribute("productos", productosDtos);
        return "presentation/productos-list";
    }

    @GetMapping("/productos/new")
    public String createProductosForm(@PathVariable("provedorId") Long provedorId, Model model){
        Productos productos = new Productos();
        model.addAttribute("provedorId", provedorId);
        model.addAttribute("productos", productos);
        return "presentation/productos-create";
    }

    @PostMapping("/productos/new")
    public String createProductos(@PathVariable("provedorId") Long provedorId, @Valid @ModelAttribute("productos") ProductosDto productosDto, BindingResult result, Model model){
        if(result.hasErrors()){
            model.addAttribute("productos", productosDto);
            return "presentation/productos-create";
        }
        productosService.saveProductos(provedorId, productosDto);
        //Tal vez aqui se deberia llamar a provedorService para que busque el provedor
        return "redirect:presentation/provedor/edit/{provedorId}";
    }
    @GetMapping("/productos/{productosId}/delete")
    public String deleteProductos(@PathVariable("productosId") Long productosId) {
        productosService.deleteProductos(productosId);
        return "redirect:presentation/productos";
    }

    @GetMapping("/productos/edit/{productosId}")
    public String editProductosForm(@PathVariable("productosId") Long productosId, Model model) {
        ProductosDto productos = productosService.findProductosById(productosId);
        model.addAttribute("productos", productos);
        return "presentation/productos-edit";
    }
    @PostMapping("/productos/edit/{productosId}")
    public String editProductos(@PathVariable("productosId") Long productosId,
                               @Valid @ModelAttribute("productos") ProductosDto productos,
                               BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("productos", productos);
            return "presentation/productos-edit";
        }
        ProductosDto productosDto = productosService.findProductosById(productosId);
        productos.setId(productosId);
        productos.setProvedor(productosDto.getProvedor());
        productosService.updateProductos(productos);
        return "redirect:/productos"; //Aqui puede que se redireccione a la provedor/edit
    }

    //se necesita ver un producto especifico?
}
