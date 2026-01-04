package com.example.demo.singletons;

public class Configuration {
    private static Configuration config;
    private Configuration(){}
    public static Configuration getConfig(){
        if(config==null){
            config=new Configuration();
        }
        return config;
    }
}
