package br.com.triageflow.DTO;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
public class AtendimentoDTO {

    private Long pacienteId;
    private Long triagemId;

}