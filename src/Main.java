public class Main {
    public static void main(String[] args) {
        Computer gamingPc = new Computer.ComputerBuilder()
                .withCpu("Intel Core i9-14900K")
                .withGpu("NVIDIA RTX 4090")
                .withRam(64)
                .withStorage(2000)
                .withPsu("850W Gold")
                .withCase("Lian Li PC-O11 Dynamic")
                .build();

        System.out.println(gamingPc);

    }
}
