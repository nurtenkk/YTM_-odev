
package computer_store;

public class Computer {

    private boolean liquidCooling;
    private String CPU;
    private int RamGB;
    private String Storage;
    private boolean wifi;
    private String gpu;

    private Computer(Builder builder) {
        this.liquidCooling = builder.liquidCooling;
        this.CPU = builder.CPU;
        this.RamGB = builder.RamGB;
        this.Storage = builder.Storage;
        this.wifi = builder.wifi;
        this.gpu = builder.gpu;
    }

    @Override
    public String toString() {
        return "Computer{" +
                "liquidCooling=" + liquidCooling +
                ", CPU='" + CPU + '\'' +
                ", RamGB=" + RamGB +
                ", Storage='" + Storage + '\'' +
                ", wifi=" + wifi +
                ", gpu='" + gpu + '\'' +
                '}';
    }

    public static class Builder {

        private boolean liquidCooling = false;
        private final String CPU;
        private final int RamGB;
        private String Storage = "256 GB SSD";
        private boolean wifi = false;
        private String gpu = null;

        public Builder(int ramGB, String CPU) {
            this.RamGB = ramGB;
            this.CPU = CPU;
        }

        public Builder Storage(String Storage) {
            this.Storage = Storage;
            return this;
        }

        public Builder gpu(String gpu) {
            this.gpu = gpu;
            return this;
        }

        public Builder wifi(boolean wifi) {
            this.wifi = wifi;
            return this;
        }

        public Builder liquidCooling(boolean liquidCooling) {
            this.liquidCooling = liquidCooling;
            return this;
        }

        public Computer build() {
            if (gpu != null && RamGB < 16) {
                throw new IllegalStateException(
                        "Ekran kartı sistemi için en az 16 GB RAM olmalı"
                );
            }

            return new Computer(this);
        }
    }
}
