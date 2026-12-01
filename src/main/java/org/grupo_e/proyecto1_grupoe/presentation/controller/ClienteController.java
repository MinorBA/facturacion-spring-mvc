package org.grupo_e.proyecto1_grupoe.presentation.controller;

import jakarta.validation.Valid;
import org.grupo_e.proyecto1_grupoe.data.dto.ClienteDto;
import org.grupo_e.proyecto1_grupoe.data.dto.ProvedorDto;
import org.grupo_e.proyecto1_grupoe.data.service.ClienteService;
import org.grupo_e.proyecto1_grupoe.data.service.ProvedorService;
import org.grupo_e.proyecto1_grupoe.data.service.UserService;
import org.grupo_e.proyecto1_grupoe.logic.models.Cliente;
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
public class ClienteController {
    private ClienteService clienteService;
    private ProvedorService provedorService;
    private UserService userService;

    @Autowired
    public ClienteController(ClienteService clienteService, UserService userService, ProvedorService provedorService) {
        this.clienteService = clienteService;
        this.userService = userService;
        this.provedorService = provedorService;
    }

    @GetMapping("/cliente")
    public String listCliente(Model model){
        UserEntity user = new UserEntity();
        List<ClienteDto> clienteDtos = clienteService.findAllCliente();
        String username = SecurityUtil.getSessionUser();
        if(username!=null){
            user = userService.findByUsername(username);
            model.addAttribute("user", user);
        }
        model.addAttribute("user", user);
        model.addAttribute("cliente", clienteDtos);
        return "presentation/cliente-list";
    }

    @GetMapping("/cliente/{provedorId}")
    public String listClienteDelProvedor(@PathVariable("provedorId")Long provedorId,Model model){
        UserEntity user = new UserEntity();
        ProvedorDto provedorDto = provedorService.findProvedorById(provedorId);
        List<Cliente> clientes = provedorDto.getClientesList();
        String username = SecurityUtil.getSessionUser();
        if(username!=null){
            user = userService.findByUsername(username);
            model.addAttribute("user", user);
        }
        model.addAttribute("user", user);
        model.addAttribute("cliente", clientes);
        return "presentation/cliente-list";
    }

    @GetMapping("/cliente/new/{provedorId}")
    public String createClienteForm(@PathVariable("provedorId") Long provedorId, Model model){
        Cliente cliente = new Cliente();
        model.addAttribute("provedorId", provedorId);
        model.addAttribute("cliente", cliente);
        return "presentation/cliente-create";
    }

    @PostMapping("/cliente/{provedorId}")
    public String createCliente(@PathVariable("provedorId") Long provedorId,@Valid @ModelAttribute("cliente") ClienteDto clienteDto,
                                BindingResult result, Model model){
        if(result.hasErrors()){
            model.addAttribute("cliente", clienteDto);
            return "presentation/cliente-create";
        }
        clienteService.saveCliente(provedorId, clienteDto);
        return "redirect:/provedor"; //ideal que vuelva al provedor edit
    }
    @GetMapping("/cliente/delete/{clienteId}")
    public String deleteCliente(@PathVariable("clienteId") Long clienteId) {
        Provedor provedor = clienteService.findClienteById(clienteId).getProvedor();
        clienteService.deleteCliente(clienteId);
        return "redirect:/cliente/" + provedor.getId();
    }

    @GetMapping("/cliente/edit/{clienteId}")
    public String editClienteForm(@PathVariable("clienteId") Long clienteId, Model model) {
        ClienteDto cliente = clienteService.findClienteById(clienteId);
        model.addAttribute("cliente", cliente);
        return "presentation/cliente-edit";
    }
    @PostMapping("/cliente/edit/{clienteId}")
    public String editCliente(@PathVariable("clienteId") Long clienteId,
                                @Valid @ModelAttribute("cliente") ClienteDto cliente,
                                BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("cliente", cliente);
            return "presentation/cliente-edit";
        }
        ClienteDto clienteDto = clienteService.findClienteById(clienteId);
        cliente.setId(clienteId);
        cliente.setProvedor(clienteDto.getProvedor());
        clienteService.updateCliente(cliente);
        return "redirect:/cliente/" + cliente.getProvedor().getId();
    }


}
