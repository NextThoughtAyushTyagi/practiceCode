package com.practice.patterns.Singleton;

public class ConfigurationManager {


    private ConfigurationManager() {
    }

    private static class Holder {
        private static ConfigurationManager instance = new ConfigurationManager();

    }

    public static ConfigurationManager getInstance() {
        return Holder.instance;
    }

}
