
package br.com.triageflow.DTO;

import br.com.triageflow.model.PerfilUsuario;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
public class UsuarioRespostaDTO {

    private Long id;
    private String nome;
    private String email;
    private PerfilUsuario perfil;
}
