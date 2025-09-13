public class Computer {
    private final String cpu;
    private final String gpu;
    private final int ram;         // in GB
    private final int storage;     // in GB
    private final String psu;
    private final String computerCase;

    private Computer(ComputerBuilder builder) {
        this.cpu = builder.cpu;
        this.gpu = builder.gpu;
        this.ram = builder.ram;
        this.storage = builder.storage;
        this.psu = builder.psu;
        this.computerCase = builder.computerCase;
    }

    public String getCpu() { return cpu; }
    public String getGpu() { return gpu; }
    public int getRam() { return ram; }
    public int getStorage() { return storage; }
    public String getPsu() { return psu; }
    public String getComputerCase() { return computerCase; }

    @Override
    public String toString() {
        return """
                Computer Configuration:
                CPU: %s
                GPU: %s
                RAM: %d GB
                Storage: %d GB
                PSU: %s
                Case: %s
                """.formatted(cpu, gpu, ram, storage, psu, computerCase);
    }

    // Builder как inner static class
    public static class ComputerBuilder {
        private String cpu;
        private String gpu;
        private int ram;
        private int storage;
        private String psu;
        private String computerCase;

        public ComputerBuilder withCpu(String cpu) {
            this.cpu = cpu;
            return this;
        }

        public ComputerBuilder withGpu(String gpu) {
            this.gpu = gpu;
            return this;
        }

        public ComputerBuilder withRam(int ram) {
            this.ram = ram;
            return this;
        }

        public ComputerBuilder withStorage(int storage) {
            this.storage = storage;
            return this;
        }

        public ComputerBuilder withPsu(String psu) {
            this.psu = psu;
            return this;
        }

        public ComputerBuilder withCase(String computerCase) {
            this.computerCase = computerCase;
            return this;
        }

        public Computer build() {
            validate();
            return new Computer(this);
        }

        private void validate() {
            if (cpu == null || cpu.isBlank()) {
                throw new IllegalArgumentException("CPU must not be empty");
            }
            if (ram <= 0) {
                throw new IllegalArgumentException("RAM must be greater than 0");
            }
            if (storage <= 0) {
                throw new IllegalArgumentException("Storage must be greater than 0");
            }
        }
    }
}
