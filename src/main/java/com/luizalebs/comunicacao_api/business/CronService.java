package com.luizalebs.comunicacao_api.business;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.luizalebs.comunicacao_api.api.dto.ComunicacaoOutDTO;
import com.luizalebs.comunicacao_api.api.dto.EmailRequestDTO;
import com.luizalebs.comunicacao_api.business.service.ComunicacaoService;
import com.luizalebs.comunicacao_api.business.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CronService {
    private final ComunicacaoService service;
    private final EmailService emailService;


    @Value("${comunicacao.email}")
    private String email;
    @Value("${comunicacao.senha}")
    private String senha;

    @Scheduled(cron = "${cron.horario}")
    public void buscaporperiodo() {


        LocalDateTime horaFutura = LocalDateTime.now().plusHours(1);
        LocalDateTime horaFutureMaisCinco = LocalDateTime.now().plusHours(1).plusMinutes(5);


        List<ComunicacaoOutDTO> listaAgendamentos = service.buscaTarefasAgendadasPorPeriodo(horaFutura, horaFutureMaisCinco);
        listaAgendamentos.stream()
                .map(EmailRequestDTO::new)
                .forEach(emailService::enviarEmail);


    }

}


