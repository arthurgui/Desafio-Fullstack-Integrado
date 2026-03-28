package com.example.backend.beneficio;

import com.example.backend.beneficio.dto.BeneficioCreateRequest;
import com.example.backend.beneficio.dto.BeneficioUpdateRequest;
import com.example.backend.beneficio.dto.TransferRequest;
import com.example.ejb.Beneficio;
import com.example.ejb.BeneficioEjbService;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BeneficioService {

    private final BeneficioRepository repository;
    private final BeneficioEjbService ejbService;

    public BeneficioService(BeneficioRepository repository, BeneficioEjbService ejbService) {
        this.repository = repository;
        this.ejbService = ejbService;
    }

    public List<Beneficio> list() {
        return repository.findAll();
    }

    public Beneficio get(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Beneficio não encontrado: id=" + id));
    }

    @Transactional
    public Beneficio create(BeneficioCreateRequest request) {
        Beneficio entity = new Beneficio();
        entity.setNome(request.nome());
        entity.setDescricao(request.descricao());
        entity.setValor(request.valor());
        entity.setAtivo(request.ativo() == null ? Boolean.TRUE : request.ativo());
        return repository.save(entity);
    }

    @Transactional
    public Beneficio update(Long id, BeneficioUpdateRequest request) {
        Beneficio entity = get(id);
        if (request.nome() != null) {
            entity.setNome(request.nome());
        }
        if (request.descricao() != null) {
            entity.setDescricao(request.descricao());
        }
        if (request.valor() != null) {
            entity.setValor(request.valor());
        }
        if (request.ativo() != null) {
            entity.setAtivo(request.ativo());
        }
        return repository.save(entity);
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Beneficio não encontrado: id=" + id);
        }
        repository.deleteById(id);
    }

    public void transfer(TransferRequest request) {
        ejbService.transfer(request.fromId(), request.toId(), request.amount());
    }
}
