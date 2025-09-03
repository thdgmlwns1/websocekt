package com.example.demo.service;

import com.example.demo.Repository.PlaceRepository;
import com.example.demo.Repository.SpaceRepository;
import com.example.demo.dto.PlaceRequest;
import com.example.demo.entity.Place;
import com.example.demo.entity.Space;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PlaceService {
    private final PlaceRepository placeRepository;
    private final SpaceRepository spaceRepository;
    private final SimpMessagingTemplate messagingTemplate;

    @Transactional
    public Place addPlace(Long spaceId, PlaceRequest request) {
        Space space = spaceRepository.findById(spaceId)
                .orElseThrow(() -> new IllegalArgumentException("Space not found"));

        // 롬복 빌더로 생성
        Place place = Place.builder()
                .name(request.name())
                .address(request.address())
                .latitude(request.latitude())
                .longitude(request.longitude())
                .space(space)
                .build();

        Place saved = placeRepository.save(place);

        // 같은 스페이스 구독자들에게 실시간 전송
        messagingTemplate.convertAndSend("/subscribe/spaces/" + spaceId, saved);

        return saved;
    }

    public List<Place> getPlaces(Long spaceId) {
        return placeRepository.findBySpaceId(spaceId);
    }
}

