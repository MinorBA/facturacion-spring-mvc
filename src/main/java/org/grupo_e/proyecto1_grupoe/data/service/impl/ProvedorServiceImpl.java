package org.grupo_e.proyecto1_grupoe.data.service.impl;

import org.grupo_e.proyecto1_grupoe.data.dto.ProvedorDto;
import org.grupo_e.proyecto1_grupoe.data.repository.ProvedorRepository;
import org.grupo_e.proyecto1_grupoe.data.repository.UserRepository;
import org.grupo_e.proyecto1_grupoe.data.service.ProvedorService;
import org.grupo_e.proyecto1_grupoe.logic.models.Provedor;
import org.grupo_e.proyecto1_grupoe.logic.models.UserEntity;
import org.grupo_e.proyecto1_grupoe.logic.security.SecurityUtil;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import static org.grupo_e.proyecto1_grupoe.data.mapper.ProvedorMapper.maptoProvedor;
import static org.grupo_e.proyecto1_grupoe.data.mapper.ProvedorMapper.maptoProvedorDto;

@Service
public class ProvedorServiceImpl implements ProvedorService {
   private ProvedorRepository provedorRepository;
   private UserRepository userRepository;

   public ProvedorServiceImpl(ProvedorRepository provedorRepository, UserRepository userRepository) {
       this.provedorRepository = provedorRepository;
       this.userRepository = userRepository;
   }

    @Override
    public ProvedorDto findProvedorById(long id) {
    Provedor provedor = provedorRepository.findById(id).get();
    return maptoProvedorDto(provedor);
    }

    @Override
    public Provedor saveProvedor(ProvedorDto provedorDto) {
        String username = SecurityUtil.getSessionUser();
        UserEntity user = userRepository.findByUsername(username);
        Provedor provedor = maptoProvedor(provedorDto);
        provedor.setCreatedBy(user);
        if(provedor.getCedula() == provedorRepository.findByCedula(provedor.getCedula()).get().getCedula()) {
            //agregar error
        }
        return provedorRepository.save(provedor);
    }

    @Override
    public void updateProvedor(ProvedorDto provedorDto) {
        String username = SecurityUtil.getSessionUser();
        UserEntity user = userRepository.findByUsername(username);
        Provedor provedor = maptoProvedor(provedorDto);
        provedorRepository.save(provedor);
    }

    @Override
    public void deleteProvedor(long id) {
       provedorRepository.deleteById(id);

    }

    @Override
    public List<ProvedorDto> findAllProvedor() {
        List<Provedor> provedor = provedorRepository.findAll();
        return provedor.stream().map((provedor1) -> maptoProvedorDto(provedor1)).collect((Collectors.toList()));
    }
}
