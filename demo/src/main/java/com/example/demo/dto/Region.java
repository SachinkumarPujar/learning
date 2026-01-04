package com.example.demo.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Optional;

@Builder
@Getter
@Setter
public class Region {
    private String regionId;
    private String regionName;
    private List<Zone> zones;
    private Optional<Integer> radius;
}
