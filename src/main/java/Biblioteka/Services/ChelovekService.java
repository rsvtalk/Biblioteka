package Biblioteka.Services;

import Biblioteka.Models.Chelovek;
import Biblioteka.Repositories.ChelovekRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class ChelovekService {

    ChelovekRepository chelovekRepository;

    @Autowired
    public ChelovekService(ChelovekRepository chelovekRepository) {
        this.chelovekRepository = chelovekRepository;
    }

    public List<Chelovek> getCheloveki() {
        return chelovekRepository.findAll();
    }

    public Page<Chelovek> getCheloveki(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("fio"));
        return chelovekRepository.findAll(pageable);
    }

    public Chelovek getChelovek(int id) {
        return chelovekRepository.findById(id).orElse(null);
    }

    @Transactional
    public void addChelovek(Chelovek chelovek) {
        chelovekRepository.save(chelovek);
    }

    @Transactional
    public void updateChelovek(int id, Chelovek chelovek) {
        chelovek.setId(id);
        chelovekRepository.save(chelovek);
    }

    @Transactional
    public void deleteChelovek(int id) {
        chelovekRepository.deleteById(id);
    }

    public Optional<Chelovek> uzheExiste(Chelovek chelovek) {
        return chelovekRepository.findByFioAndYear(chelovek.getFio(), chelovek.getYear());
    }

    public List<Chelovek> searchChelovekiByFio(String search) {
        return chelovekRepository.findByFioContainingIgnoreCase(search);
    }

}
