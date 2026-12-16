package br.com.rampageSneakers.demo.rampageSneakers.products;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;

import java.net.URI;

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
@SecurityRequirement(name = "bearer-key")
public class SneakerController {

    private final SneakerService sneakerService;

    @PostMapping
    public ResponseEntity<SneakerDTO> register(@RequestBody @Valid SneakerDTO dto, UriComponentsBuilder uriBuilder) {
        SneakerDTO sneakerDTO = sneakerService.createSneaker(dto);
        URI address = uriBuilder.path("/sneakers/{id}").buildAndExpand(sneakerDTO.getId()).toUri();
        return ResponseEntity.created(address).body(sneakerDTO);
    }

    @GetMapping()
    public ResponseEntity<Page<SneakerDTO>> getAllSneakers(@PageableDefault(size = 10) Pageable pagination) {
        Page<SneakerDTO> sneakers = sneakerService.searchAll(pagination);
        return ResponseEntity.ok(sneakers);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SneakerDTO> selectById(@PathVariable @NotNull Long id) {
        SneakerDTO sneakerDTO = sneakerService.getById(id);
        return ResponseEntity.ok(sneakerDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SneakerDTO> updateSneaker(@PathVariable @NotNull Long id,
            @RequestBody @Valid SneakerDTO dto) {
        SneakerDTO updatedSneaker = sneakerService.updateSneaker(id, dto);
        return ResponseEntity.ok(updatedSneaker);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSneaker(@PathVariable @NotNull Long id) {
        sneakerService.deleteProductSneaker(id);
        return ResponseEntity.noContent().build();
    }
}
