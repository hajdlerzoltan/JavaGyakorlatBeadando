
package org.example.demo.service;

import org.example.demo.dto.StatisztikaDto;
import org.example.demo.repository.ToronyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StatisztikaService {

    private final ToronyRepository toronyRepository;

    public StatisztikaService(ToronyRepository toronyRepository) {
        this.toronyRepository = toronyRepository;
    }

    // Szélerőművek száma megyénként
    public List<StatisztikaDto> getMegyeStatisztika() {
        return convertToDto(toronyRepository.findDarabByMegye());
    }

    // Szélerőművek száma régiónként
    public List<StatisztikaDto> getRegioStatisztika() {
        return convertToDto(toronyRepository.findDarabByRegio());
    }

    // Telepített szélerőművek száma évenként
    public List<StatisztikaDto> getEvStatisztika() {
        return convertToDto(toronyRepository.findDarabByEv());
    }

    // Repository eredmények átalakítása DTO objektumokká
    private List<StatisztikaDto> convertToDto(List<Object[]> results) {

        return results.stream()
                .map(row -> new StatisztikaDto(
                        String.valueOf(row[0]),
                        ((Number) row[1]).longValue()
                ))
                .toList();
    }
}
