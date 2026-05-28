package dev.java.barbearia_apirest.repository;

import dev.java.barbearia_apirest.entity.Barbeiro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BarbeiroRepository extends JpaRepository<Barbeiro, Long>{
}
