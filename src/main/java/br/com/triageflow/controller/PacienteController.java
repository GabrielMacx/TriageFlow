package br.com.triageflow.controller;

import br.com.triageflow.model.Paciente;
import br.com.triageflow.service.PacienteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import br.com.triageflow.DTO.PacienteDTO;
import br.com.triageflow.DTO.PacienteRespostaDTO;
import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    private final PacienteService pacienteService;

    public PacienteController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

    @PostMapping
    public ResponseEntity<PacienteRespostaDTO> salvar(
            @Valid @RequestBody PacienteDTO pacienteDTO) {

        Paciente paciente = new Paciente();
        paciente.setNome(pacienteDTO.getNome());
        paciente.setDataNascimento(pacienteDTO.getDataNascimento());

        Paciente salvo = pacienteService.salvar(paciente);

        PacienteRespostaDTO resposta = new PacienteRespostaDTO();
        resposta.setId(salvo.getId());
        resposta.setNome(salvo.getNome());
        resposta.setDataNascimento(salvo.getDataNascimento());

        return ResponseEntity.status(201).body(resposta);
    }

    private PacienteRespostaDTO converterPaciente(Paciente paciente) {

        PacienteRespostaDTO resposta = new PacienteRespostaDTO();

        resposta.setId(paciente.getId());
        resposta.setNome(paciente.getNome());
        resposta.setDataNascimento(paciente.getDataNascimento());

        return resposta;
    }

    @GetMapping
    public ResponseEntity<List<PacienteRespostaDTO>> listarTodos() {

        List<Paciente> pacientes = pacienteService.listarTodos();

        List<PacienteRespostaDTO> resposta = new ArrayList<>();

        for (Paciente paciente : pacientes) {
            resposta.add(converterPaciente(paciente));
        }

        return ResponseEntity.ok(resposta);
    }

    // Busca um paciente pelo seu ID.
    @GetMapping("/{id}")
    public ResponseEntity<PacienteRespostaDTO> buscarPorId(@PathVariable Long id) {

        var busca = pacienteService.buscarPorId(id);

        if (busca.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Paciente paciente = busca.get();

        PacienteRespostaDTO resposta = converterPaciente(paciente);

        return ResponseEntity.ok(resposta);
    }

    // Exclui um paciente pelo seu ID.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarPorId(@PathVariable Long id) {
        if (pacienteService.buscarPorId(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        pacienteService.deletarPorId(id);
        return ResponseEntity.noContent().build();
    }
}