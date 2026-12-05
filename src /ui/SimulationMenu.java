package ui;

import config.SimulationConfig;

public class SimulationMenu {

    private SimulationInput input;

    public SimulationMenu() {
        input = new SimulationInput();
    }

    public SimulationConfig configureSimulation() {

        System.out.println("==================================");
        System.out.println("    CCS ENROLLMENT SIMULATION");
        System.out.println("    Ateneo de Naga University");
        System.out.println("    BS Computer Science");
        System.out.println("==================================");

        return input.getConfiguration();
    }
}