package agh.ics.oop;

import agh.ics.oop.model.Animal;
import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.RectangularMap;
import agh.ics.oop.model.Vector2d;
import agh.ics.oop.model.WorldMap;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SimulationIntegrationTest {

    @Test
    void shouldIgnoreInvalidInputs() {
        // given
        String[] args = {"invalid", "f", "0", "   ", "r", "wrong"};
        List<MoveDirection> directions = OptionsParser.parse(args);
        List<Animal> animals = List.of(new Animal(new Vector2d(2, 2)));
        WorldMap<Animal, Vector2d> map = new RectangularMap(5, 5);
        // when
        Simulation<Animal, Vector2d> simulation = new Simulation<>(animals, directions, map);
        simulation.run();
        // then
        Animal animal = simulation.getObjects().getFirst();
        assertTrue(animal.isAt(new Vector2d(2, 3)));
        assertEquals(">", animal.toString());
    }

    @Test
    void shouldHandleEmptyInput() {
        // given
        String[] args = {};
        List<MoveDirection> directions = OptionsParser.parse(args);
        List<Animal> animals = List.of(new Animal(new Vector2d(2, 2)));
        WorldMap<Animal, Vector2d> map = new RectangularMap(5, 5);
        // when
        Simulation<Animal, Vector2d> simulation = new Simulation<>(animals, directions, map);
        simulation.run();
        // then
        Animal animal = simulation.getObjects().getFirst();
        assertTrue(animal.isAt(new Vector2d(2, 2)));
        assertEquals("^", animal.toString());
    }

    @Test
    void shouldCorrectlyChangeOrientationTurningRight() {
        // given
        String[] args = {"r", "r", "r"};
        List<MoveDirection> directions = OptionsParser.parse(args);
        List<Animal> animals = List.of(new Animal(new Vector2d(2, 2)));
        WorldMap<Animal, Vector2d> map = new RectangularMap(5, 5);
        // when
        Simulation<Animal, Vector2d> simulation = new Simulation<>(animals, directions, map);
        simulation.run();
        // then
        Animal animal = simulation.getObjects().getFirst();
        assertTrue(animal.isAt(new Vector2d(2, 2)));
        assertEquals("<", animal.toString());
    }

    @Test
    void shouldCorrectlyChangeOrientationTurningLeft() {
        // given
        String[] args = {"l", "l"};
        List<MoveDirection> directions = OptionsParser.parse(args);
        List<Animal> animals = List.of(new Animal(new Vector2d(2, 2)));
        WorldMap<Animal, Vector2d> map = new RectangularMap(5, 5);
        // when
        Simulation<Animal, Vector2d> simulation = new Simulation<>(animals, directions, map);
        simulation.run();
        // then
        Animal animal = simulation.getObjects().getFirst();
        assertTrue(animal.isAt(new Vector2d(2, 2)));
        assertEquals("v", animal.toString());
    }

    @Test
    void shouldCorrectlyMoveForwardAndBackward() {
        // given
        String[] args = {"f", "r", "f", "b", "l", "b"};
        List<MoveDirection> directions = OptionsParser.parse(args);
        List<Animal> animals = List.of(new Animal(new Vector2d(2, 2)));
        WorldMap<Animal, Vector2d> map = new RectangularMap(5, 5);
        // when
        Simulation<Animal, Vector2d> simulation = new Simulation<>(animals, directions, map);
        simulation.run();
        // then
        Animal animal = simulation.getObjects().getFirst();
        assertTrue(animal.isAt(new Vector2d(2, 2)));
        assertEquals("^", animal.toString());
    }

    @Test
    void shouldRespectUpperBoundaries() {
        // given
        String[] args = {"f", "f", "r", "f", "f"};
        List<MoveDirection> directions = OptionsParser.parse(args);
        List<Animal> animals = List.of(new Animal(new Vector2d(3, 3)));
        WorldMap<Animal, Vector2d> map = new RectangularMap(5, 5);
        // when
        Simulation<Animal, Vector2d> simulation = new Simulation<>(animals, directions, map);
        simulation.run();
        // then
        Animal animal = simulation.getObjects().getFirst();
        assertTrue(animal.isAt(new Vector2d(4, 4)));
        assertEquals(">", animal.toString());
    }

    @Test
    void shouldRespecLowerBoundaries() {
        // given
        String[] args = {"b", "b", "b", "r", "b", "b", "b"};
        List<MoveDirection> directions = OptionsParser.parse(args);
        List<Animal> animals = List.of(new Animal(new Vector2d(2, 2)));
        WorldMap<Animal, Vector2d> map = new RectangularMap(5, 5);
        // when
        Simulation<Animal, Vector2d> simulation = new Simulation<>(animals, directions, map);
        simulation.run();
        // then
        Animal animal = simulation.getObjects().getFirst();
        assertTrue(animal.isAt(new Vector2d(0, 0)));
        assertEquals(">", animal.toString());
    }
}