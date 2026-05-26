package com.woop.backend.repository;

import com.woop.backend.model.Livreur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LivreurRepository extends JpaRepository<Livreur, Long> {
    List<Livreur> findByDisponibleTrue();
}
