
package br.com.triageflow.controller;

import br.com.triageflow.model.Triagem;
import br.com.triageflow.service.TriagemService;
import br.com.triageflow.DTO.TriagemDTO;
import br.com.triageflow.DTO.TriagemRespostaDTO;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.List;

/**
 * Controller responsável pelo gerenciamento das triagens.
 * Permite realizar e consultar triagens dos pacientes.
 */
@RestController
@RequestMapping("/triagens")
public class TriagemController {

    private final TriagemService triagemService;

    public TriagemController(TriagemService triagemService) {
        this.triagemService = triagemService;
    }

    // Realiza a triagem de um paciente.
    @PostMapping("/{pacienteId}")
    public ResponseEntity<TriagemRespostaDTO> realizarTriagem(
            @PathVariable Long pacienteId,
            @Valid @RequestBody TriagemDTO triagemDTO) {

        Triagem triagem = new Triagem();

        triagem.setQueixaPrincipal(triagemDTO.getQueixaPrincipal());
        triagem.setObservacoes(triagemDTO.getObservacoes());

        Triagem salva = triagemService.realizaTriagem(pacienteId, triagem);

        TriagemRespostaDTO resposta = converterTriagem(salva);

        return ResponseEntity.status(HttpStatus.CREATED).body(resposta);
    }

    // Converte uma entidade Triagem em TriagemRespostaDTO.
    private TriagemRespostaDTO converterTriagem(Triagem triagem) {

        TriagemRespostaDTO resposta = new TriagemRespostaDTO();

        resposta.setId(triagem.getId());
        resposta.setQueixaPrincipal(triagem.getQueixaPrincipal());
        resposta.setObservacoes(triagem.getObservacoes());
        resposta.setClassificacaoRisco(triagem.getClassificacaoRisco());
        resposta.setDataHora(triagem.getDataHora());

        return resposta;
    }

    // Lista todas as triagens cadastradas.
    @GetMapping
    public ResponseEntity<List<TriagemRespostaDTO>> listarTodas() {

        List<Triagem> triagens = triagemService.listaTodas();

        List<TriagemRespostaDTO> resposta = new ArrayList<>();

        for (Triagem triagem : triagens) {
            resposta.add(converterTriagem(triagem));
        }

        return ResponseEntity.ok(resposta);
    }
}
