package br.com.rampageSneakers.demo.rampageSneakers.products;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SneakerService {

    private final SneakerRepository sneakerRepository;

    private final ModelMapper modelMapper;

    public SneakerDTO createSneaker(SneakerDTO dto) {
        Sneaker sneaker = modelMapper.map(dto, Sneaker.class);
        sneakerRepository.save(sneaker);
        return modelMapper.map(sneaker, SneakerDTO.class);
    }

    public Page<SneakerDTO> searchAll(Pageable pagination) {
        return sneakerRepository
                .findAll(pagination)
                .map(s -> modelMapper.map(s, SneakerDTO.class));
    }

    public SneakerDTO getById(Long id) {
        Sneaker sneaker = sneakerRepository.findById(id).orElseThrow(() -> new EntityNotFoundException());
        return modelMapper.map(sneaker, SneakerDTO.class);
    }

    public SneakerDTO updateSneaker(Long id, SneakerDTO dto) {
        Sneaker sneaker = modelMapper.map(dto, Sneaker.class);
        sneaker.setId(id);
        sneaker = sneakerRepository.save(sneaker);
        return modelMapper.map(sneaker, SneakerDTO.class);
    }

    public void deleteProductSneaker(Long id) {
        sneakerRepository.deleteById(id);
    }

}
