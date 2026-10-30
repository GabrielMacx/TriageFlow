package br.com.triageflow.repository;

import br.com.triageflow.model.HistoricoAtendimento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HistoricoAtendimentoRepository extends JpaRepository<HistoricoAtendimento, Long> {

}