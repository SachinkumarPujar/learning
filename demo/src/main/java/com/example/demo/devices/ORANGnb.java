package com.example.demo.devices;

import com.example.demo.RealDevice;

public  class ORANGnb extends Device{



    public static int getDeviceId(int id){
        return id;
    }
    @Override
    public  void addSerialNo(String srNo) {
        serialNo=RealDevice.ORANGNB+srNo;
    }

}
