package com.example.demo.controller;

import com.example.demo.Repository.SpaceRepository;
import com.example.demo.dto.PlaceRequest;
import com.example.demo.dto.SpaceRequest;
import com.example.demo.entity.Place;
import com.example.demo.entity.Space;
import com.example.demo.service.PlaceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/spaces")
public class SpaceController {
    private final SpaceRepository spaceRepository;
    private final PlaceService placeService;

    // ✅ 여행 스페이스 생성
    @PostMapping
    public Space createSpace(@RequestBody SpaceRequest request) {
        Space space = new Space();
        space.setTitle(request.title());
        space.setDescription(request.description());
        space.setStartDate(request.startDate());
        space.setEndDate(request.endDate());
        return spaceRepository.save(space);
    }

    // 특정 스페이스 장소 조회
    @GetMapping("/{spaceId}/places")
    public List<Place> getPlaces(@PathVariable Long spaceId) {
        return placeService.getPlaces(spaceId);
    }

    // 특정 스페이스에 장소 추가
    @PostMapping("/{spaceId}/places")
    public Place addPlace(@PathVariable Long spaceId,
                          @RequestBody PlaceRequest request) {
        return placeService.addPlace(spaceId, request);
    }
}
