package br.com.triageflow.repository;

import br.com.triageflow.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Long> {

    // Busca um paciente específico pelo CPF
    Optional<Paciente> findByCpf(String cpf);

    // Busca pacientes pelo nome (ou parte dele), ignorando maiúsculas/minúsculas
    List<Paciente> findByNomeContainingIgnoreCase(String nome);

}