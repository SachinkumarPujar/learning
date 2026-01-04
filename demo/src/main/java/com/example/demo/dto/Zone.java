package com.example.demo.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Builder
@Getter
@Setter
public class Zone {
    private String zoneId;
    private String zoneName;
    private List<Device> devices;
}
