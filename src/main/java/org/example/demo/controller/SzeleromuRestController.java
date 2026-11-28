
package org.example.demo.controller;

import org.example.demo.dto.ToronyResponseDto;
import org.example.demo.service.SzeleromuService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.example.demo.dto.ToronyForm;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;

import java.net.URI;

import java.util.List;

@RestController
@RequestMapping("/api/tornyok")
public class SzeleromuRestController {

    private final SzeleromuService szeleromuService;

    public SzeleromuRestController(
            SzeleromuService szeleromuService) {

        this.szeleromuService = szeleromuService;
    }

    @GetMapping
    public ResponseEntity<List<ToronyResponseDto>> getAllTornyok() {

        List<ToronyResponseDto> tornyok =
                szeleromuService.getAllToronyDtos();

        return ResponseEntity.ok(tornyok);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ToronyResponseDto> getToronyById(
            @PathVariable Integer id) {

        ToronyResponseDto torony =
                szeleromuService.getToronyDtoById(id);

        return ResponseEntity.ok(torony);
    }

    @PostMapping
    public ResponseEntity<ToronyResponseDto> createTorony(
            @RequestBody ToronyForm form) {

        ToronyResponseDto createdTorony =
                szeleromuService.createTorony(form);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(createdTorony.getId())
                .toUri();

        return ResponseEntity
                .created(location)
                .body(createdTorony);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ToronyResponseDto> updateTorony(
            @PathVariable Integer id,
            @RequestBody ToronyForm form) {

        ToronyResponseDto updatedTorony =
                szeleromuService.updateTorony(id, form);

        return ResponseEntity.ok(updatedTorony);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTorony(
            @PathVariable Integer id) {

        szeleromuService.deleteTorony(id);

        return ResponseEntity.noContent().build();
    }
}
