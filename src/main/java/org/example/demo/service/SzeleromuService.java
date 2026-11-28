
package org.example.demo.service;

import org.example.demo.entity.Torony;
import org.example.demo.repository.MegyeRepository;
import org.example.demo.repository.HelyszinRepository;
import org.example.demo.repository.ToronyRepository;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Sort;

import java.util.List;

@Service
public class SzeleromuService {

    private final MegyeRepository megyeRepository;
    private final HelyszinRepository helyszinRepository;
    private final ToronyRepository toronyRepository;

    public SzeleromuService(
            MegyeRepository megyeRepository,
            HelyszinRepository helyszinRepository,
            ToronyRepository toronyRepository) {

        this.megyeRepository = megyeRepository;
        this.helyszinRepository = helyszinRepository;
        this.toronyRepository = toronyRepository;
    }

    public List<Torony> getAllTornyok() {
        return toronyRepository.findAll(
                Sort.by(Sort.Direction.ASC, "id")
        );
    }

    public long getMegyeCount() {
        return megyeRepository.count();
    }

    public long getHelyszinCount() {
        return helyszinRepository.count();
    }

    public long getToronyCount() {
        return toronyRepository.count();
    }
}
