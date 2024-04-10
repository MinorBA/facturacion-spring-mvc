package org.grupo_e.proyecto1_grupoe.presentation.controller;

import jakarta.validation.Valid;
import org.grupo_e.proyecto1_grupoe.data.dto.ProvedorDto;
import org.grupo_e.proyecto1_grupoe.data.service.ProvedorService;
import org.grupo_e.proyecto1_grupoe.data.service.UserService;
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
public class ProvedorController {
    private ProvedorService provedorService;
    private UserService userService;

    @Autowired
    public ProvedorController(ProvedorService provedorService, UserService userService) {
        this.provedorService = provedorService;
        this.userService = userService;
    }
    @GetMapping("/")
    public String home() {
        return "presentation/provedor-list";
    }
    @GetMapping("/provedor")
    public String listProvedor(Model model) {
        UserEntity user = new UserEntity();
        List<ProvedorDto> provedor = provedorService.findAllProvedor();
        String username = SecurityUtil.getSessionUser();
        if(username!=null){
            user = userService.findByUsername(username);
            model.addAttribute("user", user);
        }
        model.addAttribute("user", user);
        model.addAttribute("provedor", provedor);
        return "presentation/provedor-list";
    }
    @GetMapping("/provedor/new")
    public String createProvedorForm(Model model) {
        ProvedorDto provedor = new ProvedorDto();
        model.addAttribute("provedor", provedor);
        return "presentation/provedor-create";
    }
    @GetMapping("/provedor/{provedorId}/delete")
    public String deleteProvedor(@PathVariable("provedorId") Long provedorId) {
        provedorService.deleteProvedor(provedorId);
        return "redirect:provedor";
    }
    @PostMapping("/provedor/new")
    public String createProvedor(@Valid @ModelAttribute("provedor") ProvedorDto provedorDto, BindingResult result, Model model) {
       if(result.hasErrors()){
           model.addAttribute("provedor", provedorDto);
           return "presentation/provedor-create";
       }
        provedorService.saveProvedor(provedorDto);
        return "redirect:/provedor";
    }
    @GetMapping("/provedor/edit/{provedorId}")
    public String editProvedorForm(@PathVariable("provedorId") Long provedorId, Model model) {
        ProvedorDto provedor = provedorService.findProvedorById(provedorId);
        model.addAttribute("provedor", provedor);
        return "presentation/provedor-edit";
    }
    @PostMapping("/provedor/edit/{provedorId}")
    public String editProvedor(@PathVariable("provedorId") Long provedorId,
                               @Valid @ModelAttribute("provedor") ProvedorDto provedor,
                               BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("provedor", provedor);
            return "presentation/provedor-edit";
        }
        provedor.setId(provedorId);
        provedorService.updateProvedor(provedor);
        return "redirect:/provedor";
    }

    @GetMapping("/provedor/view/{provedorId}")
    public String showProvedor(@PathVariable("provedorId") Long provedorId, Model model) {
        UserEntity user = new UserEntity();
        ProvedorDto provedor = provedorService.findProvedorById(provedorId);
        String username = SecurityUtil.getSessionUser();
        if(username != null) { //creo que aquí tambien se debio agregar esto
            user = userService.findByUsername(username);
            model.addAttribute("user", user);
        }
        model.addAttribute("user", user);
        model.addAttribute("provedor", provedor);
        return "presentation/provedor-view";
    }
}
