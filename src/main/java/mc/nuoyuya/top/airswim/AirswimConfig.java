package mc.nuoyuya.top.airswim;

public class AirswimConfig {
    public static boolean isSwimming = false;
    public static boolean requireOxygen = false;

    // 线程安全的设置方法
    public static synchronized void setSwimming(boolean swimming) {
        isSwimming = swimming;
        System.out.println("[AirSwim] Swimming mode: " + (swimming ? "ENABLED" : "DISABLED"));
    }

    public static synchronized void setRequireOxygen(boolean require) {
        requireOxygen = require;
        System.out.println("[AirSwim] Oxygen requirement: " + (require ? "ON" : "OFF"));
    }

    public static synchronized boolean isSwimming() {
        return isSwimming;
    }

    public static synchronized boolean requireOxygen() {
        return requireOxygen;
    }
}