import config.SimulationConfig;
import engine.Simulation;
import ui.SimulationMenu;

public class Main {

    public static void main(String[] args) {

        SimulationMenu menu = new SimulationMenu();

        SimulationConfig config = menu.configureSimulation();

        Simulation simulation = new Simulation(config);

        simulation.start();
    }
}
