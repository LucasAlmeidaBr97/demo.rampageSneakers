package br.com.rampageSneakers.demo.rampageSneakers.products;

import java.util.List;


import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SneakerService {

    private final SneakerRepository sneakerRepository;

    private final ModelMapper modelMapper;

    public SneakerResponseDTO createSneaker(SneakerCreateRequestDTO dto) {
        Sneaker sneaker = modelMapper.map(dto, Sneaker.class);
        Sneaker savedSneaker = sneakerRepository.save(sneaker);
        return toResponseDTO(savedSneaker);
    }

    private SneakerResponseDTO toResponseDTO(Sneaker sneaker) {
        return new SneakerResponseDTO(
                sneaker.getId(),
                sneaker.getProductName(),
                sneaker.getProductPrice(),
                sneaker.getBrand(),
                sneaker.getGender(),
                sneaker.getType(),
                sneaker.getShaftHeight());
    }

    public List<SneakerResponseDTO> searchAll() {
        return sneakerRepository.findAll().stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public SneakerResponseDTO getById(Long id) {
        Sneaker sneaker = sneakerRepository.findById(id).orElseThrow(() -> new EntityNotFoundException());
        return toResponseDTO(sneaker);
    }

	public SneakerResponseDTO updateSneaker(Long id, SneakerCreateRequestDTO dto) {
		Sneaker sneaker = modelMapper.map(dto, Sneaker.class);
        sneaker.setId(id);
        sneaker = sneakerRepository.save(sneaker);
        return toResponseDTO(sneaker);
	}

}
