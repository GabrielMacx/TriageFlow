
package br.com.triageflow.controller;

import br.com.triageflow.model.Triagem;
import br.com.triageflow.service.TriagemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
    public ResponseEntity<Triagem> realizarTriagem(
            @PathVariable Long pacienteId,
            @RequestBody Triagem triagem) {

        Triagem salva =
                triagemService.realizaTriagem(pacienteId, triagem);

        return ResponseEntity.ok(salva);
    }

    // Lista todas as triagens cadastradas.
    @GetMapping
    public ResponseEntity<List<Triagem>> listarTodas() {
        return ResponseEntity.ok(triagemService.listaTodas());
    }
}

