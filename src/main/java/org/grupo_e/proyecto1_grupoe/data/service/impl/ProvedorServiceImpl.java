package org.grupo_e.proyecto1_grupoe.data.service.impl;

import org.grupo_e.proyecto1_grupoe.data.dto.ProvedorDto;
import org.grupo_e.proyecto1_grupoe.data.repository.ProvedorRepository;
import org.grupo_e.proyecto1_grupoe.data.repository.UserRepository;
import org.grupo_e.proyecto1_grupoe.data.service.ProvedorService;
import org.grupo_e.proyecto1_grupoe.logic.models.Provedor;
import org.grupo_e.proyecto1_grupoe.logic.models.UserEntity;
import org.grupo_e.proyecto1_grupoe.logic.security.SecurityUtil;
import org.grupo_e.proyecto1_grupoe.data.repository.FacturasRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

import static org.grupo_e.proyecto1_grupoe.data.mapper.ProvedorMapper.maptoProvedor;
import static org.grupo_e.proyecto1_grupoe.data.mapper.ProvedorMapper.maptoProvedorDto;

@Service
public class ProvedorServiceImpl implements ProvedorService {
   private ProvedorRepository provedorRepository;
   private UserRepository userRepository;
   private FacturasRepository facturasRepository;

   public ProvedorServiceImpl(ProvedorRepository provedorRepository, UserRepository userRepository,
                              FacturasRepository facturasRepository) {
       this.provedorRepository = provedorRepository;
       this.userRepository = userRepository;
       this.facturasRepository = facturasRepository;
   }

    @Override
    public ProvedorDto findProvedorById(long id) {
    Provedor provedor = provedorRepository.findById(id).get();
    return maptoProvedorDto(provedor);
    }

    @Override
    public Provedor saveProvedor(ProvedorDto provedorDto) {
        String username = SecurityUtil.getSessionUser();
        UserEntity user = findSessionUser(username);
        Provedor provedor = maptoProvedor(provedorDto);
        provedor.setCreatedBy(user);
        return provedorRepository.save(provedor);
    }

    @Override
    public void updateProvedor(ProvedorDto provedorDto) {
        String username = SecurityUtil.getSessionUser();
        UserEntity user = findSessionUser(username);
        Provedor provedor = maptoProvedor(provedorDto);
        provedor.setCreatedBy(user);
        provedorRepository.save(provedor);
    }

    // La sesión guarda el email como nombre (ver CustomUserDetailsService), con username como respaldo
    private UserEntity findSessionUser(String name) {
        if (name == null) {
            return null;
        }
        UserEntity user = userRepository.findByEmail(name);
        return user != null ? user : userRepository.findFirstByUsername(name);
    }

    @Override
    @Transactional
    public void deleteProvedor(long id) {
        // Las facturas se borran primero: referencian a clientes y productos del proveedor,
        // y si se borran después Hibernate intenta poner cliente_id en null.
        facturasRepository.deleteAll(facturasRepository.findByProvedorId(id));
        facturasRepository.flush();
        provedorRepository.deleteById(id);
    }

    @Override
    public List<ProvedorDto> findAllProvedor() {
        List<Provedor> provedor = provedorRepository.findAll();
        return provedor.stream().map((provedor1) -> maptoProvedorDto(provedor1)).collect((Collectors.toList()));
    }
}
