package agh.ics.oop;
import agh.ics.oop.model.*;

import java.util.List;

public class World {
    public static void main(String[] args) {
        System.out.println("Start");

        try {
            List<MoveDirection> directions = OptionsParser.parse(args);
            List<Vector2d> positions = List.of(new Vector2d(2,2), new Vector2d(3,4));

            WorldMap map = new GrassField(10);
            map.addListener(new ConsoleMapDisplay());

            Simulation simulation = new Simulation(positions, directions, map);
            simulation.run();
        } catch (UnsupportedParameterException exception) {
            System.out.println("Błąd parametrów: " + exception.getMessage());
        }

        System.out.println("Stop");
    }
}
