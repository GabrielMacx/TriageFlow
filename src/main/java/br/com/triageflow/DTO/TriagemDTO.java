package br.com.triageflow.DTO;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Getter
@Setter
@NoArgsConstructor
public class TriagemDTO {

    @NotBlank(message = "A queixa principal é obrigatória.")
    @Size(max = 500, message = "A queixa principal deve ter no máximo 500 caracteres.")
    private String queixaPrincipal;

    @Size(max = 1000, message = "As observações devem ter no máximo 1000 caracteres.")
    private String observacoes;
}