package br.com.triageflow.DTO;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class AtendimentoRespostaDTO {

    private Long id;
    private Long pacienteId;
    private Long triagemId;
    private String status;
    private LocalDateTime criadoEm;
    private LocalDateTime iniciadoEm;
    private LocalDateTime finalizadoEm;

}