package br.com.triageflow.repository;

import br.com.triageflow.model.HistoricoAtendimento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HistoricoAtendimentoRepository extends JpaRepository<HistoricoAtendimento, Long> {

    // Lista os registos de histórico associados a um atendimento específico pelo ID
    List<HistoricoAtendimento> findByAtendimentoId(Long atendimentoId);

}