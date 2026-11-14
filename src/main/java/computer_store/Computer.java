package computer_store;

import kahve_dükkanı.Coffee;

public class Computer {
    private boolean liquidCooling;
    private String CPU;
    private String RamGB;
    private String Storage;
    private boolean wifi;
    private String gpu;

    private Computer(Builder builder) {
        this.liquidCooling = liquidCooling;
        this.CPU = CPU;
        this.RamGB = RamGB;
        this.Storage = Storage;
        this.wifi = wifi;
        this.gpu = gpu;
    }

    @Override
    public String toString() {
        return "Computer{" +
                "liquidCooling=" + liquidCooling +
                ", CPU='" + CPU + '\'' +
                ", RamGB='" + RamGB + '\'' +
                ", Storage='" + Storage + '\'' +
                ", wifi=" + wifi +
                ", gpu='" + gpu + '\'' +
                '}';
    }
    public static class Builder{
        private boolean liquidCooling=false;
        private final String CPU;
        private final String RamGB;
        private String Storage="256 GB SSD";
        private boolean wifi=false;
        private String gpu=null;
    }

    public Builder(String ramGB, String CPU) {
        this.RamGB = ramGB;
        this.CPU = CPU;
    }
    public Builder Storage(String Storage){
        this.Storage=Storage;
        return this;
    }
    public Builder gpu(String gpu){
        this.gpu=gpu;
        return this;
    }
    public Builder wifi(boolean wifi){
        this.wifi=wifi;
        return this;
    }
    public Builder liquidCooling(boolean liquidCooling){
        this.liquidCooling=liquidCooling;
        return this;
    }
    public Computer build(){
        if(gpu != null && RamGB < 16){
            throw new IllegalStateException("ekran kartı sistemi en az 16 gb olmalı");
        }return new Computer(this);
    }
}
