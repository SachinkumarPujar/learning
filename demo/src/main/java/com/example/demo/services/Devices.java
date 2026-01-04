package com.example.demo.services;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class Devices <T>{
     private List<T> list;
    public void addDevice(T device){
        list.add(device);
    }

    List<T> getDevices(){
        return list;
    }
}
