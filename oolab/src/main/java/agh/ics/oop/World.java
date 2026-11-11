package agh.ics.oop;
import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.RectangularMap;
import agh.ics.oop.model.WorldMap;
import agh.ics.oop.model.Vector2d;
import agh.ics.oop.model.TextMap;
import agh.ics.oop.model.Animal;
import java.util.List;

public class World {
    public static void main(String[] args) {
        System.out.println("Start");

        List<MoveDirection> directions = OptionsParser.parse(args);
        List<Animal> animals = List.of(new Animal(new Vector2d(2,2)), new Animal(new Vector2d(3,4)));

        WorldMap<Animal, Vector2d> map = new RectangularMap(5, 5);
        Simulation<Animal, Vector2d> simulation = new Simulation<>(animals, directions, map);
        simulation.run();

        List<String> texts = List.of("Ala", "ma", "sowoniedźwiedzia");
        WorldMap<String, Integer> textMap = new TextMap();
        Simulation<String, Integer> textSimulation = new Simulation<>(texts, directions, textMap);
        textSimulation.run();

        System.out.println("Stop");
    }
}
