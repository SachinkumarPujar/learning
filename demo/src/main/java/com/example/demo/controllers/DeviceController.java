package com.example.demo.controllers;

import com.example.demo.RealDevice;
import com.example.demo.Status;
import com.example.demo.constants.ApllicationConstants;
import com.example.demo.devices.ORANDu;
import com.example.demo.devices.ORANGnb;
import com.example.demo.dto.*;
import com.example.demo.services.Devices;
import com.example.demo.tasks.Counter;
import com.example.demo.tasks.Invoker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.codec.multipart.FilePart;
import org.springframework.web.bind.annotation.*;

import java.nio.file.Path;
import java.util.*;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path="api")
public class DeviceController<T extends String> {

//    @Autowired
//    ApllicationConstants apllicationConstants;

    @Autowired
    Devices<ORANGnb> ornGnbDevices;

    @Autowired
    Devices<ORANDu> oranDevices;


    @Value("${"+ApllicationConstants.applicationName+"}")
    String applicationName;

    final Logger logger=LoggerFactory.getLogger(DeviceController.class);



    @GetMapping(path="/devices")
    ResponseEntity<Map> getAllDevices(){
        Map<String,Object> mp=new HashMap<>();
        mp.put("name","Sachin");
        mp.put("sirName","Pujar");
        mp.put("age",35);
        mp.put("apllicationName", applicationName);
        for(Map.Entry<String, Object> mp1:mp.entrySet()){
            System.out.println(mp1.getKey());
        }
        mp.entrySet().forEach(System.out::println);
            Devices<ORANGnb> devices=new Devices<ORANGnb>();
        ORANGnb oranGnbDevice=new ORANGnb();
        oranGnbDevice.addSerialNo("123");
        List<Integer> li=new ArrayList<Integer>();
        li.add(1);
        li.add(2);
        li.add(3);
        li.add(null);
        li.add(null);
        li.stream().filter(item->!item.equals(null)).toList();
        li.stream().forEach(a->{System.out.println(ORANGnb.getDeviceId(a));});


        ORANDu oranDU=new ORANDu();
        ornGnbDevices.addDevice(oranGnbDevice);
        return ResponseEntity.of(Optional.of(mp));
    }


    @GetMapping(path="/getDevicesByRegionZone")
    public ResponseEntity<List<Region>> getDevicesByRegionZone(){
        Device device= Device.builder().type(RealDevice.ORANDU).name("ORANDU").id("ORANDU_1").build();
        Zone zone=Zone.builder().zoneName("Kalasipalya").zoneId("zone_1").devices(List.of(device)).build();
        Region region=Region.builder().regionId("region_1").regionName("Bengaluru").zones(List.of(zone)).build();
        return ResponseEntity.status(200).body(List.of(region));

    }


    @GetMapping(path="/getCounter")
    public ResponseEntity<Integer> getCounter() throws InterruptedException {
        Counter cntr=new Counter();
       Executor executor = new Invoker();
        executor.execute( () -> {
            // task to be performed
            for(int i=0;i<10000;i++) {
                cntr.increament();
            }
            for(int i=0;i<10000;i++) {
                cntr.increament();
            }
        });
        executor.execute( () -> {
            // task to be performed
            for(int i=0;i<10000;i++) {
                cntr.increament();
            }
        });
//        Runnable rnb=()->{
//            for(int i=0;i<10000;i++) {
//                cntr.increament();
//            }
//        };
//        Thread thrd=new Thread(rnb);
//        Thread thread1=new Thread(rnb);
//        thrd.start();
//        thread1.start();
//
//        thrd.join();
//        thread1.join();
        return ResponseEntity.status(200).body(Counter.count);

    }

    @PostMapping(path = "/import")
    DeviceResponse importDeviceInfo( FilePart config){
        Counter cnt=new Counter();
   Runnable run1=()->{
       cnt.increament();
   };

        Thread th1=new Thread(run1);
        Thread th2=new Thread(run1);
        th2.start();

        th1.start();


   logger.info(String.valueOf(new StringBuilder("HI")));

        System.out.println(config.getClass().getFields());
        DeviceResponse dr=DeviceResponse.builder().status(Status.SUCCESS).build();
        return dr;
    }

    @PostMapping(path = "/saveDevice")
    DeviceResponse saveDeviceInfo( Config config){



        System.out.println(config.getClass().getFields());
        DeviceResponse dr=DeviceResponse.builder().status(Status.SUCCESS).build();
      return dr;
    }
}
