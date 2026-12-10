
package br.com.triageflow.service;

import br.com.triageflow.DTO.CadastroUsuarioDTO;
import br.com.triageflow.DTO.LoginDTO;
import br.com.triageflow.model.PerfilUsuario;
import br.com.triageflow.model.Usuario;
import br.com.triageflow.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public UsuarioService(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public Usuario cadastrar(CadastroUsuarioDTO dto) {

        if (usuarioRepository.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException(
                    "Este email já está cadastrado."
            );
        }

        Usuario usuario = new Usuario();

        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());
        usuario.setSenha(passwordEncoder.encode(dto.getSenha()));
        usuario.setPerfil(PerfilUsuario.PROFISSIONAL);

        return usuarioRepository.save(usuario);
    }

    public String autenticar(LoginDTO dto) {

        Usuario usuario = usuarioRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Email ou senha incorretos."
                ));

        if (!passwordEncoder.matches(dto.getSenha(), usuario.getSenha())) {
            throw new IllegalArgumentException(
                    "Email ou senha incorretos."
            );
        }

        return jwtService.gerarToken(usuario.getEmail());
    }
}