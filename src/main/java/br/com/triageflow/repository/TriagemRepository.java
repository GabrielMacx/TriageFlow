package br.com.triageflow.repository;

import br.com.triageflow.model.Triagem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TriagemRepository extends JpaRepository<Triagem, Long> {

    // Busca a triagem vinculada a um determinado paciente pelo ID
    Optional<Triagem> findByPacienteId(Long pacienteId);

}