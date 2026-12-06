package br.com.rampageSneakers.demo.rampageSneakers.products;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/sneakers")
@RequiredArgsConstructor
public class SneakerController {

    private final SneakerService sneakerService;

    @PostMapping
    public void register(@RequestBody @Valid SneakerDTO sneakerDTO) {
        sneakerService.createSneaker(sneakerDTO);
    }

    @GetMapping()
    public Page<SneakerDTO> getAllSneakers(@PageableDefault(size = 10) Pageable pagination) {
        return sneakerService.searchAll(pagination);
    }

    @GetMapping("/{id}")
    public SneakerDTO selectById(@PathVariable @NotNull Long id) {
        return sneakerService.getById(id);
    }

    @PutMapping("/{id}")
    public SneakerDTO updateSneaker(@PathVariable @NotNull Long id,
            @RequestBody @Valid SneakerDTO dto) {
        SneakerDTO updatedSneaker = sneakerService.updateSneaker(id, dto);
        return updatedSneaker;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSneaker(@PathVariable @NotNull Long id) {
        sneakerService.deleteProductSneaker(id);
        return ResponseEntity.noContent().build();
    }
}
