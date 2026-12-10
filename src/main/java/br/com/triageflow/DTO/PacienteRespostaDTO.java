package br.com.triageflow.DTO;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class PacienteRespostaDTO {

    private Long id;
    private String nome;
    private LocalDate dataNascimento;

}