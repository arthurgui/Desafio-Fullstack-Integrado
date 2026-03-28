package com.example.backend.beneficio;

import com.example.backend.beneficio.dto.BeneficioCreateRequest;
import com.example.backend.beneficio.dto.BeneficioResponse;
import com.example.backend.beneficio.dto.TransferRequest;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class BeneficioApiIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void shouldListSeededBeneficios() {
        ResponseEntity<BeneficioResponse[]> response = restTemplate.getForEntity("/api/v1/beneficios", BeneficioResponse[].class);
        org.assertj.core.api.Assertions.assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        org.assertj.core.api.Assertions.assertThat(response.getBody()).isNotNull();
        org.assertj.core.api.Assertions.assertThat(response.getBody().length).isGreaterThanOrEqualTo(2);
    }

    @Test
    void shouldCreateAndFetchBeneficio() {
        BeneficioCreateRequest create = new BeneficioCreateRequest("Beneficio C", "Descrição C", new BigDecimal("123.45"), true);
        ResponseEntity<BeneficioResponse> created = restTemplate.postForEntity("/api/v1/beneficios", create, BeneficioResponse.class);
        org.assertj.core.api.Assertions.assertThat(created.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        org.assertj.core.api.Assertions.assertThat(created.getBody()).isNotNull();

        Long id = created.getBody().id();
        ResponseEntity<BeneficioResponse> fetched = restTemplate.getForEntity("/api/v1/beneficios/" + id, BeneficioResponse.class);
        org.assertj.core.api.Assertions.assertThat(fetched.getStatusCode()).isEqualTo(HttpStatus.OK);
        org.assertj.core.api.Assertions.assertThat(fetched.getBody()).isNotNull();
        org.assertj.core.api.Assertions.assertThat(fetched.getBody().nome()).isEqualTo("Beneficio C");
    }

    @Test
    void shouldTransferBetweenBeneficios() {
        BeneficioResponse fromBefore = restTemplate.getForObject("/api/v1/beneficios/1", BeneficioResponse.class);
        BeneficioResponse toBefore = restTemplate.getForObject("/api/v1/beneficios/2", BeneficioResponse.class);

        org.assertj.core.api.Assertions.assertThat(fromBefore).isNotNull();
        org.assertj.core.api.Assertions.assertThat(toBefore).isNotNull();

        TransferRequest request = new TransferRequest(1L, 2L, new BigDecimal("100.00"));
        ResponseEntity<Void> transfer = restTemplate.postForEntity("/api/v1/beneficios/transfer", request, Void.class);
        org.assertj.core.api.Assertions.assertThat(transfer.getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);

        BeneficioResponse fromAfter = restTemplate.getForObject("/api/v1/beneficios/1", BeneficioResponse.class);
        BeneficioResponse toAfter = restTemplate.getForObject("/api/v1/beneficios/2", BeneficioResponse.class);

        org.assertj.core.api.Assertions.assertThat(fromAfter.valor()).isEqualByComparingTo(fromBefore.valor().subtract(new BigDecimal("100.00")));
        org.assertj.core.api.Assertions.assertThat(toAfter.valor()).isEqualByComparingTo(toBefore.valor().add(new BigDecimal("100.00")));
    }

    @Test
    void shouldRejectTransferWhenInsufficientFunds() {
        TransferRequest request = new TransferRequest(2L, 1L, new BigDecimal("999999.00"));
        ResponseEntity<String> response = restTemplate.exchange(
                "/api/v1/beneficios/transfer",
                HttpMethod.POST,
                new HttpEntity<>(request),
                String.class
        );
        org.assertj.core.api.Assertions.assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    }
}
