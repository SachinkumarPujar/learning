package com.example.demo.dto;

import com.example.demo.RealDevice;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class Device {
    private RealDevice type;
    private String id;
    private String name;
}
