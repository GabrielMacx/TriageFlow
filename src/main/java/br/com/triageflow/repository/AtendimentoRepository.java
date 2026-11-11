package br.com.triageflow.repository;

import br.com.triageflow.model.Atendimento;
import br.com.triageflow.model.StatusAtendimento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AtendimentoRepository extends JpaRepository<Atendimento, Long> {

    // O Spring entende "findBy" + "Status" porque o atributo na classe Atendimento se chama 'status'
    List<Atendimento> findByStatus(StatusAtendimento status);

    // Busca todos os atendimentos de um paciente específico pelo ID dele
    List<Atendimento> findByPacienteId(Long pacienteId);

}