package Biblioteka.Repositories;

import Biblioteka.Models.Kniga;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface KnigaRepository extends JpaRepository<Kniga, Integer> {
    List<Kniga> findByOwnerId(int id);

    Optional<Kniga> findByNameAndAvtorAndYear(String name, String avtor, int year);

    Page<Kniga> findAll(Pageable pageable);

    List<Kniga> findByNameStartingWithOrAvtorStartingWith(String name, String avtor);
}
