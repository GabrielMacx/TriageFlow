package br.com.triageflow.DTO;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import jakarta.validation.constraints.Past;

@Getter
@Setter
@NoArgsConstructor
public class PacienteDTO {

    @NotBlank(message = "O nome do paciente é obrigatório.")
    @Size(max = 120, message = "O nome deve ter no máximo 120 caracteres.")
    private String nome;

    @Past(message = "A data de nascimento deve estar no passado.")
    private LocalDate dataNascimento;
}