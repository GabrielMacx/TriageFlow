package br.com.triageflow.service;

import br.com.triageflow.model.ClassificacaoRisco;
import br.com.triageflow.model.Paciente;
import br.com.triageflow.model.Triagem;
import br.com.triageflow.repository.PacienteRepository;
import br.com.triageflow.repository.TriagemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TriagemService {

    private final TriagemRepository triagemRepository;
    private final PacienteRepository pacienteRepository;

    public TriagemService(TriagemRepository triagemRepository, PacienteRepository pacienteRepository) {
        this.triagemRepository = triagemRepository;
        this.pacienteRepository = pacienteRepository;
    }

    public ClassificacaoRisco calcularClassificacaoRisco(String queixaPrincipal) {
        if (queixaPrincipal == null || queixaPrincipal.isBlank()) {
            return ClassificacaoRisco.VERDE;
        }

        String queixa = queixaPrincipal.toLowerCase();

        if (queixa.contains("dor no peito") || queixa.contains("falta de ar") || queixa.contains("desmaio")) {
            return ClassificacaoRisco.VERMELHO;
        }
        if (queixa.contains("febre alta") || queixa.contains("dor intensa") || queixa.contains("hemorragia")) {
            return ClassificacaoRisco.LARANJA;
        }
        if (queixa.contains("vômito") || queixa.contains("tontura") || queixa.contains("dor moderada")) {
            return ClassificacaoRisco.AMARELO;
        }

        return ClassificacaoRisco.VERDE;
    }

    @Transactional
    public Triagem realizaTriagem(Long pacienteId, Triagem triagem) {
        Paciente paciente = pacienteRepository.findById(pacienteId)
                .orElseThrow(() -> new IllegalArgumentException("Paciente não encontrado!"));

        triagem.setPaciente(paciente);

        if (triagem.getDataHora() == null) {
            triagem.setDataHora(LocalDateTime.now());
        }

        if (triagem.getClassificacaoRisco() == null) {
            ClassificacaoRisco risco = calcularClassificacaoRisco(triagem.getQueixaPrincipal());
            triagem.setClassificacaoRisco(risco);
        }

        return triagemRepository.save(triagem);
    }

    public List<Triagem> listaTodas() {
        return triagemRepository.findAll();
    }
}
