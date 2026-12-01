package br.com.rampageSneakers.demo.rampageSneakers.products;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/sneakers")
@RequiredArgsConstructor
public class SneakerController {

    private final SneakerService sneakerService;

    @PostMapping
    public void register(@RequestBody @Valid SneakerCreateRequestDTO sneakerDTO) {
        System.out.println("NOVO PRODUTO CADASTRADO: " + sneakerService.createSneaker(sneakerDTO));
        System.out.println("====================================================================");
    }

    @GetMapping()
    public List<SneakerResponseDTO> getAllSneakers() {
        return sneakerService.searchAll();
    }

    @GetMapping("/{id}")
    public SneakerResponseDTO selectById(@PathVariable Long id) {
        return sneakerService.getById(id);
    }

    @PutMapping("/{id}")
    public SneakerResponseDTO updateSneaker(@PathVariable @NotNull Long id, @RequestBody @Valid SneakerCreateRequestDTO dto){
        SneakerResponseDTO updatedSneaker = sneakerService.updateSneaker(id, dto); 
        return updatedSneaker;   
    }
}
