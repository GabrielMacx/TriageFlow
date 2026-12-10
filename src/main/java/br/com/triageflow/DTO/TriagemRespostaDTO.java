package br.com.triageflow.DTO;

import br.com.triageflow.model.ClassificacaoRisco;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class TriagemRespostaDTO {

    private Long id;
    private String queixaPrincipal;
    private String observacoes;
    private ClassificacaoRisco classificacaoRisco;
    private LocalDateTime dataHora;

}