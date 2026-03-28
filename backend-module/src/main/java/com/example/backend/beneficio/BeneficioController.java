package com.example.backend.beneficio;

import com.example.backend.beneficio.dto.BeneficioCreateRequest;
import com.example.backend.beneficio.dto.BeneficioResponse;
import com.example.backend.beneficio.dto.BeneficioUpdateRequest;
import com.example.backend.beneficio.dto.TransferRequest;
import com.example.ejb.Beneficio;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/beneficios")
public class BeneficioController {

    private final BeneficioService service;

    public BeneficioController(BeneficioService service) {
        this.service = service;
    }

    @GetMapping
    public List<BeneficioResponse> list() {
        return service.list().stream().map(BeneficioController::toResponse).toList();
    }

    @GetMapping("/{id}")
    public BeneficioResponse get(@PathVariable Long id) {
        return toResponse(service.get(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BeneficioResponse create(@RequestBody @Valid BeneficioCreateRequest request) {
        return toResponse(service.create(request));
    }

    @PutMapping("/{id}")
    public BeneficioResponse update(@PathVariable Long id, @RequestBody @Valid BeneficioUpdateRequest request) {
        return toResponse(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @PostMapping("/transfer")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void transfer(@RequestBody @Valid TransferRequest request) {
        service.transfer(request);
    }

    private static BeneficioResponse toResponse(Beneficio entity) {
        return new BeneficioResponse(
                entity.getId(),
                entity.getNome(),
                entity.getDescricao(),
                entity.getValor(),
                entity.getAtivo(),
                entity.getVersion()
        );
    }
}
