package Biblioteka.Services;

import Biblioteka.Models.Chelovek;
import Biblioteka.Models.Kniga;
import Biblioteka.Repositories.KnigaRepository;
import jakarta.persistence.Transient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class KnigaService{

    KnigaRepository knigaRepository;

    @Autowired
    public KnigaService(KnigaRepository knigaRepository) {
        this.knigaRepository = knigaRepository;
    }

    @Transient
    private Boolean isYearSort = false;

    public List<Kniga> getKnigi() {
        return knigaRepository.findAll();
    }

    public Page<Kniga> getKnigi(int page, int size) {
        if(!isYearSort) {
            Pageable pageable = PageRequest.of(page, size, Sort.by("name", "avtor"));
            return knigaRepository.findAll(pageable);
        } else {
            Pageable pageable = PageRequest.of(page, size, Sort.by("year"));
            return knigaRepository.findAll(pageable);
        }
    }

    public Kniga getKniga(int id) {
        return knigaRepository.findById(id).orElse(null);
    }

    @Transactional
    public void addKniga(Kniga kniga) {
        knigaRepository.save(kniga);
    }

    @Transactional
    public void updateKniga(int id, Kniga kniga) {
        kniga.setId(id);
        knigaRepository.save(kniga);
    }

    @Transactional
    public void deleteKniga(int id) {
        knigaRepository.deleteById(id);
    }

    public Optional<Chelovek> showOwner(int id) {
        return knigaRepository.findById(id).map(Kniga::getOwner);
    }

    @Transactional
    public void release(int id) {
        knigaRepository.findById(id).ifPresent(e -> {
            e.setOwner(null);
            e.setDateOfTaking(null);
        });
    }

    @Transactional
    public void change(int id, Chelovek chel) {
        knigaRepository.findById(id).ifPresent(e -> {
            e.setOwner(chel);
            e.setDateOfTaking(new Timestamp(System.currentTimeMillis()));});
    }

    public Optional<Kniga> uzheExiste(Kniga kniga) {
        return knigaRepository.findByNameAndAvtorAndYear(kniga.getName(),
                kniga.getAvtor(), kniga.getYear());
    }

    public List<Kniga> showKnigi(int id) {
        return knigaRepository.findByOwnerId(id);
    }

    public List<Kniga> findKnigi(String start) {
        return knigaRepository.findByNameStartingWithOrAvtorStartingWith(start,start);
    }

    public Boolean getYearSort() {
        return isYearSort;
    }

    public void toggleSort() {
        isYearSort = !isYearSort;
    }
}
