
package org.example.demo.service;

import org.example.demo.dto.ToronyForm;
import org.example.demo.dto.ToronyResponseDto;
import org.example.demo.entity.Helyszin;
import org.example.demo.entity.Torony;
import org.example.demo.repository.HelyszinRepository;
import org.example.demo.repository.MegyeRepository;
import org.example.demo.repository.ToronyRepository;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Year;
import java.util.List;

@Service
public class SzeleromuService {

    private final MegyeRepository megyeRepository;
    private final HelyszinRepository helyszinRepository;
    private final ToronyRepository toronyRepository;

    public SzeleromuService(MegyeRepository megyeRepository,
                            HelyszinRepository helyszinRepository,
                            ToronyRepository toronyRepository) {

        this.megyeRepository = megyeRepository;
        this.helyszinRepository = helyszinRepository;
        this.toronyRepository = toronyRepository;
    }

    // Összes toronyrekord lekérése
    public List<Torony> getAllTornyok() {

        return toronyRepository.findAll(
                Sort.by(Sort.Direction.ASC, "id")
        );
    }

    // Megyék száma
    public long getMegyeCount() {
        return megyeRepository.count();
    }

    // Helyszínek száma
    public long getHelyszinCount() {
        return helyszinRepository.count();
    }

    // Toronyrekordok száma
    public long getToronyCount() {
        return toronyRepository.count();
    }

    // Összes helyszín lekérése
    public List<Helyszin> getAllHelyszinek() {

        return helyszinRepository.findAll(
                Sort.by(Sort.Direction.ASC, "nev")
        );
    }

    // Egy toronyrekord lekérése azonosító alapján
    public Torony getToronyById(Integer id) {

        return toronyRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "A toronyrekord nem található!"
                ));
    }

    // Szerkesztési űrlap feltöltése
    public ToronyForm getToronyForm(Integer id) {

        Torony torony = getToronyById(id);

        return new ToronyForm(
                torony.getHelyszin().getId(),
                torony.getDarab(),
                torony.getTeljesitmeny(),
                torony.getKezdev()
        );
    }

    // REST API - Összes rekord lekérése DTO formátumban
    @Transactional(readOnly = true)
    public List<ToronyResponseDto> getAllToronyDtos() {

        return getAllTornyok()
                .stream()
                .map(this::convertToDto)
                .toList();
    }

    // REST API - Egy rekord lekérése DTO formátumban
    @Transactional(readOnly = true)
    public ToronyResponseDto getToronyDtoById(Integer id) {

        Torony torony = getToronyById(id);

        return convertToDto(torony);
    }

    // CREATE - Új rekord létrehozása
    @Transactional
    public ToronyResponseDto createTorony(ToronyForm form) {

        validateToronyForm(form);

        Helyszin helyszin = getHelyszinById(
                form.getHelyszinId()
        );

        Torony torony = new Torony();

        torony.setHelyszin(helyszin);
        torony.setDarab(form.getDarab());
        torony.setTeljesitmeny(form.getTeljesitmeny());
        torony.setKezdev(form.getKezdev());

        Torony savedTorony = toronyRepository.save(torony);

        return convertToDto(savedTorony);
    }

    // UPDATE - Meglévő rekord módosítása
    @Transactional
    public ToronyResponseDto updateTorony(
            Integer id, ToronyForm form) {

        validateToronyForm(form);

        Torony torony = getToronyById(id);

        Helyszin helyszin = getHelyszinById(
                form.getHelyszinId()
        );

        torony.setHelyszin(helyszin);
        torony.setDarab(form.getDarab());
        torony.setTeljesitmeny(form.getTeljesitmeny());
        torony.setKezdev(form.getKezdev());

        Torony savedTorony = toronyRepository.save(torony);

        return convertToDto(savedTorony);
    }

    // DELETE - Rekord törlése
    @Transactional
    public void deleteTorony(Integer id) {

        Torony torony = getToronyById(id);

        toronyRepository.delete(torony);
    }

    // Entity átalakítása REST válasz DTO-vá
    private ToronyResponseDto convertToDto(Torony torony) {

        return new ToronyResponseDto(
                torony.getId(),
                torony.getHelyszin().getId(),
                torony.getHelyszin().getNev(),
                torony.getHelyszin().getMegye().getNev(),
                torony.getHelyszin().getMegye().getRegio(),
                torony.getDarab(),
                torony.getTeljesitmeny(),
                torony.getKezdev()
        );
    }

    // Helyszín lekérése azonosító alapján
    private Helyszin getHelyszinById(Integer id) {

        return helyszinRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "A kiválasztott helyszín nem található!"
                ));
    }

    // Szerveroldali adatvalidáció
    private void validateToronyForm(ToronyForm form) {

        if (form.getHelyszinId() == null
                || form.getHelyszinId() <= 0) {

            throw new IllegalArgumentException(
                    "A helyszín kiválasztása kötelező!"
            );
        }

        if (form.getDarab() == null
                || form.getDarab() <= 0) {

            throw new IllegalArgumentException(
                    "A darabszámnak pozitív egész számnak kell lennie!"
            );
        }

        if (form.getTeljesitmeny() == null
                || form.getTeljesitmeny() <= 0) {

            throw new IllegalArgumentException(
                    "A teljesítménynek pozitív egész számnak kell lennie!"
            );
        }

        if (form.getKezdev() == null
                || form.getKezdev() < 1900
                || form.getKezdev() > Year.now().getValue()) {

            throw new IllegalArgumentException(
                    "A kezdőévnek 1900 és az aktuális év közé kell esnie!"
            );
        }
    }
}
