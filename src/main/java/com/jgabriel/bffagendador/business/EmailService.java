package com.jgabriel.bffagendador.business;

import com.jgabriel.bffagendador.business.dto.out.TarefasDTOResponse;
import com.jgabriel.bffagendador.infrastructure.client.EmailClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {
    private final EmailClient emailClient;

    public void enviaEmail(TarefasDTOResponse dto) {
        emailClient.enviarEmail(dto);
    }
}
