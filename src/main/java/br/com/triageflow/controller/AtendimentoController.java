
package br.com.triageflow.controller;

import br.com.triageflow.model.Atendimento;
import br.com.triageflow.model.StatusAtendimento;
import br.com.triageflow.service.AtendimentoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import br.com.triageflow.DTO.AtendimentoRespostaDTO;

import java.util.ArrayList;
import java.util.List;

/**
 * Controller responsável pelo gerenciamento dos atendimentos.
 * Controla a geração, consulta da fila e atualização de status.
 */
@RestController
@RequestMapping("/atendimentos")
public class AtendimentoController {

    private final AtendimentoService atendimentoService;

    public AtendimentoController(AtendimentoService atendimentoService) {
        this.atendimentoService = atendimentoService;
    }

    // Gera um atendimento a partir de uma triagem.
    @PostMapping("/gerar/{triagemId}")
    public ResponseEntity<AtendimentoRespostaDTO> gerarAtendimento(
            @PathVariable Long triagemId) {

        Atendimento atendimento =
                atendimentoService.gerarAtendimento(triagemId);

        AtendimentoRespostaDTO resposta = converterAtendimento(atendimento);

        return ResponseEntity.status(201).body(resposta);
    }

    // Consulta a fila dinâmica de atendimentos.
    @GetMapping("/fila")
    public ResponseEntity<List<AtendimentoRespostaDTO>> buscarFila() {

        List<Atendimento> atendimentos = atendimentoService.buscarFilaDinamica();

        List<AtendimentoRespostaDTO> resposta = new ArrayList<>();

        for (Atendimento atendimento : atendimentos) {
            resposta.add(converterAtendimento(atendimento));
        }

        return ResponseEntity.ok(resposta);
    }

    // Atualiza o status de um atendimento.
    @PutMapping("/{id}/status")
    public ResponseEntity<AtendimentoRespostaDTO> atualizarStatus(
            @PathVariable Long id,
            @RequestParam StatusAtendimento novoStatus,
            @RequestParam(required = false) String observacao) {

        Atendimento atualizado =
                atendimentoService.atualizarStatus(
                        id, novoStatus, observacao
                );

        AtendimentoRespostaDTO resposta = converterAtendimento(atualizado);

        return ResponseEntity.ok(resposta);
    }

    private AtendimentoRespostaDTO converterAtendimento(Atendimento atendimento) {

        AtendimentoRespostaDTO resposta = new AtendimentoRespostaDTO();

        resposta.setId(atendimento.getId());
        resposta.setPacienteId(atendimento.getPaciente().getId());
        resposta.setTriagemId(atendimento.getTriagem().getId());
        resposta.setStatus(atendimento.getStatus().name());
        resposta.setCriadoEm(atendimento.getCriadoEm());
        resposta.setIniciadoEm(atendimento.getIniciadoEm());
        resposta.setFinalizadoEm(atendimento.getFinalizadoEm());

        return resposta;
    }
}


