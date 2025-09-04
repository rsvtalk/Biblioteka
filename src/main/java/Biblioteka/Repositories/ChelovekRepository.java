package Biblioteka.Repositories;

import Biblioteka.Models.Chelovek;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ChelovekRepository extends JpaRepository<Chelovek, Integer> {
    Optional<Chelovek> findByFioAndYear(String fio, int year);

    List<Chelovek> findByFioContainingIgnoreCase(String search);

    Page<Chelovek> findAll(Pageable pageable);
}
