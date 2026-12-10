
package br.com.triageflow.controller;

import br.com.triageflow.DTO.CadastroUsuarioDTO;
import br.com.triageflow.DTO.LoginDTO;
import br.com.triageflow.DTO.UsuarioRespostaDTO;
import br.com.triageflow.model.Usuario;
import br.com.triageflow.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/cadastro")
    public ResponseEntity<UsuarioRespostaDTO> cadastrar(
            @Valid @RequestBody CadastroUsuarioDTO dto) {

        Usuario usuario = usuarioService.cadastrar(dto);

        UsuarioRespostaDTO resposta = new UsuarioRespostaDTO();
        resposta.setId(usuario.getId());
        resposta.setNome(usuario.getNome());
        resposta.setEmail(usuario.getEmail());
        resposta.setPerfil(usuario.getPerfil());

        return ResponseEntity.status(HttpStatus.CREATED).body(resposta);
    }


    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginDTO dto) {

        String token = usuarioService.autenticar(dto);

        return ResponseEntity.ok(token);
    }

}