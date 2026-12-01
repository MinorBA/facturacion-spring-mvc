package org.grupo_e.proyecto1_grupoe.data.service;

import org.grupo_e.proyecto1_grupoe.data.dto.ProvedorDto;
import org.grupo_e.proyecto1_grupoe.logic.models.Provedor;

import java.util.List;

public interface ProvedorService {
    ProvedorDto findProvedorById(long id);
    Provedor saveProvedor(ProvedorDto provedorDto);
    void updateProvedor(ProvedorDto provedorDto);
    void deleteProvedor(long id);
    List<ProvedorDto> findAllProvedor();
}
