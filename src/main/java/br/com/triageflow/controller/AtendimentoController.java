
package br.com.triageflow.controller;

import br.com.triageflow.model.Atendimento;
import br.com.triageflow.model.StatusAtendimento;
import br.com.triageflow.service.AtendimentoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
    public ResponseEntity<Atendimento> gerarAtendimento(
            @PathVariable Long triagemId) {

        Atendimento atendimento =
                atendimentoService.gerarAtendimento(triagemId);

        return ResponseEntity.ok(atendimento);
    }

    // Consulta a fila dinâmica de atendimentos.
    @GetMapping("/fila")
    public ResponseEntity<List<Atendimento>> buscarFila() {
        return ResponseEntity.ok(
                atendimentoService.buscarFilaDinamica()
        );
    }

    // Atualiza o status de um atendimento.
    @PutMapping("/{id}/status")
    public ResponseEntity<Atendimento> atualizarStatus(
            @PathVariable Long id,
            @RequestParam StatusAtendimento novoStatus,
            @RequestParam(required = false) String observacao) {

        Atendimento atualizado =
                atendimentoService.atualizarStatus(
                        id, novoStatus, observacao
                );

        return ResponseEntity.ok(atualizado);
    }
}
