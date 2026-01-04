package com.example.demo.dto;

import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

@Setter
@Getter
public class Config {
    public int memoryInGB;
    public String name;
    public  int ramInGB;

}
