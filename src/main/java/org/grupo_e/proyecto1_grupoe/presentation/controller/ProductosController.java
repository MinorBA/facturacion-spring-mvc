package org.grupo_e.proyecto1_grupoe.presentation.controller;

import jakarta.validation.Valid;
import org.grupo_e.proyecto1_grupoe.data.dto.ProductosDto;
import org.grupo_e.proyecto1_grupoe.data.dto.ProvedorDto;
import org.grupo_e.proyecto1_grupoe.data.service.ProductosService;
import org.grupo_e.proyecto1_grupoe.data.service.ProvedorService;
import org.grupo_e.proyecto1_grupoe.data.service.UserService;
import org.grupo_e.proyecto1_grupoe.logic.models.Producto;
import org.grupo_e.proyecto1_grupoe.logic.models.Provedor;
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
    private ProvedorService provedorService;
    private UserService userService;

    @Autowired
    public ProductosController(ProductosService productosService, UserService userService, ProvedorService provedorService) {
        this.productosService = productosService;
        this.userService = userService;
        this.provedorService = provedorService;
    }

    @GetMapping("/productos/{provedorId}")
    public String listProductosDelProvedor(@PathVariable("provedorId")Long provedorId, Model model){ //en este metodo falta la parte de seguridad
        ProvedorDto provedorDto = provedorService.findProvedorById(provedorId);
        List<Producto> productos = provedorDto.getProductoList();
        model.addAttribute("productos", productos);
        return "presentation/productos-list";
    }

    //Tal vez deba borrarlo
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

    @GetMapping("/productos/new/{provedorId}")
    public String createProductosForm(@PathVariable("provedorId") Long provedorId, Model model){
        Producto producto = new Producto();
        model.addAttribute("provedorId", provedorId);
        model.addAttribute("productos", producto);
        return "presentation/productos-create";
    }

    @PostMapping("/productos/{provedorId}")
    public String createProductos(@PathVariable("provedorId") Long provedorId, @Valid @ModelAttribute("productos") ProductosDto productosDto, BindingResult result, Model model){
        if(result.hasErrors()){
            model.addAttribute("provedorId", provedorId);
            model.addAttribute("productos", productosDto);
            return "presentation/productos-create";
        }
        productosService.saveProductos(provedorId, productosDto);
        return "redirect:/provedor"; //ideal que vuelva al provedor edit
    }
    @GetMapping("/productos/delete/{productosId}")
    public String deleteProductos(@PathVariable("productosId") Long productosId) {
        Provedor provedor = productosService.findProductosById(productosId).getProvedor();
        productosService.deleteProductos(productosId);
        return "redirect:/productos/" + provedor.getId();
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
        return "redirect:/productos/" + productos.getProvedor().getId();
    }

}
