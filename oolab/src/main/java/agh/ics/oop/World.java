package agh.ics.oop;
import agh.ics.oop.model.*;
import java.util.ArrayList;
import java.util.List;

public class World {
    public static void main(String[] args) {
        System.out.println("Start");

        List<MoveDirection> directions;
        try {
            directions = OptionsParser.parse(args);
        } catch (UnsupportedParameterException exception) {
            System.out.println("Błąd parametrów: " + exception.getMessage());
            return;
        }

        List<Vector2d> positions = List.of(new Vector2d(2,2), new Vector2d(3,4));

        ConsoleMapDisplay display = new ConsoleMapDisplay();

        List<Simulation> simulations = new ArrayList<>();
        for (int i = 0; i < 10000; i++) {
            WorldMap map = (i % 2 == 0) ? new RectangularMap(10, 10) : new GrassField(10);
            map.addListener(display);
            simulations.add(new Simulation(positions, directions, map));
        }

        SimulationEngine engine = new SimulationEngine(simulations);
        engine.runAsync();
        try {
            engine.awaitSimulationsEnd();
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            System.out.println("Przerwano oczekiwanie: " + exception.getMessage());
        }

        System.out.println("Stop");
    }
}
