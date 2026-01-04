package com.example.demo.devices;

import com.example.demo.RealDevice;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;


public abstract class Device {
    String serialNo;
    RealDevice parent;
    abstract void addSerialNo(String srNo);


}
