package com.example.demo.dto;

import com.example.demo.Status;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;


@Builder
public class DeviceResponse {
public Status status;
}
