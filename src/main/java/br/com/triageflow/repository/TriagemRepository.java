package br.com.triageflow.repository;

import br.com.triageflow.model.Triagem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TriagemRepository extends JpaRepository<Triagem, Long> {

}