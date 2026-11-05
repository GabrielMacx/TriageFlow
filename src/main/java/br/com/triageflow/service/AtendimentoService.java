package br.com.triageflow.service;

import br.com.triageflow.model.*;
import br.com.triageflow.repository.AtendimentoRepository;
import br.com.triageflow.repository.HistoricoAtendimentoRepository;
import br.com.triageflow.repository.TriagemRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AtendimentoService {

    private final AtendimentoRepository atendimentoRepository;
    private final TriagemRepository triagemRepository;
    private final HistoricoAtendimentoRepository historicoAtendimentosRepository;

    // vai criar um registro de atendimento, depois que terminar a triagem vai definir o estado como "aguardando"
    @Transactional
    public Atendimento gerarAtendimento(Long triagemId) {
        Triagem triagem = triagemRepository.findById(triagemId)
                .orElseThrow(() -> new EntityNotFoundException("Triagem não encontrada!"));

        Atendimento atendimento = new Atendimento();
        atendimento.setTriagem(triagem);
        atendimento.setPaciente(triagem.getPaciente());
        atendimento.setStatus(StatusAtendimento.AGUARDANDO);

        Atendimento salvo = atendimentoRepository.save(atendimento);

        // resgistra a criação do atendimento no histórico

        registrarHistorico(salvo, null, StatusAtendimento.AGUARDANDO, "Atendimento iniciado e inserido na fila de espera.");

        return salvo;
    }

    // vai buscar à base de dados todos os atendimentos que esteja aguardando e ordenalos basedos nos criterios
    public List<Atendimento> buscarFilaDinamica() {
        List<Atendimento> aguardando = atendimentoRepository.findByStatus(StatusAtendimento.AGUARDANDO);

        return aguardando.stream()
                .sorted(Comparator.comparing((Atendimento a) -> {
                    ClassificacaoRisco risco = a.getTriagem().getClassificacaoRisco();
                    if (risco == null) return 99; // segurança caso venha nulo
                    switch (risco) {
                        case VERMELHO: return 1;
                        case LARANJA:  return 2;
                        case AMARELO:  return 3;
                        case VERDE:    return 4;
                        case AZUL:     return 5;
                        default:       return 6;
                    }
                }).thenComparing(Atendimento::getCriadoEm))
                .collect(Collectors.toList());
    }


    @Transactional

    // verifica pelo id se o atendimento existe
    public Atendimento atualizarStatus(Long atendimentoId, StatusAtendimento novoStatus, String observacao) {
        Atendimento atendimento = atendimentoRepository.findById(atendimentoId)
                .orElseThrow(() -> new EntityNotFoundException("Atendimento não encontrado!"));

        StatusAtendimento statusAnterior = atendimento.getStatus();

        atendimento.setStatus(novoStatus);

        // altera o estado do atendimento
        if (novoStatus == StatusAtendimento.EM_ATENDIMENTO && atendimento.getIniciadoEm() == null) {
            atendimento.setIniciadoEm(LocalDateTime.now());
        }

        if (novoStatus == StatusAtendimento.FINALIZADO) {
            atendimento.setFinalizadoEm(LocalDateTime.now());
        }

        Atendimento atualizado = atendimentoRepository.save(atendimento);

        registrarHistorico(atualizado, statusAnterior, novoStatus, observacao);

        return atualizado;
    }

    private void registrarHistorico(Atendimento atendimento, StatusAtendimento statusAnterior, StatusAtendimento statusNovo, String observacao) {
        HistoricoAtendimento historico = new HistoricoAtendimento();
        historico.setAtendimento(atendimento);
        historico.setStatusAnterior(statusAnterior);
        historico.setStatusNovo(statusNovo);
        historico.setObservacao(observacao);

        historicoAtendimentosRepository.save(historico);
    }
}
