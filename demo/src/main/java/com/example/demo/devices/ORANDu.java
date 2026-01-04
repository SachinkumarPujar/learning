package com.example.demo.devices;

import com.example.demo.RealDevice;

public class ORANDu extends Device {
    public  ORANDu(){
        parent= RealDevice.ORANDU;
    }

    @Override
    void addSerialNo(String srNo) {
        serialNo=RealDevice.ORANDU+srNo;
    }
}
