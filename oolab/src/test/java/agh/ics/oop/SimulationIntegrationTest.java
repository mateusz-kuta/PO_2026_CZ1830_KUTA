package agh.ics.oop;
import agh.ics.oop.model.Animal;
import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.RectangularMap;
import agh.ics.oop.model.UnsupportedParameterException;
import agh.ics.oop.model.Vector2d;
import agh.ics.oop.model.WorldMap;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SimulationIntegrationTest {

    @Test
    void shouldSkipAnimalsPlacedOutsideBoundsButContinueSimulation() throws UnsupportedParameterException {
        // given
        String[] args = {"f", "r", "f"};
        List<MoveDirection> directions = OptionsParser.parse(args);
        List<Vector2d> positions = List.of(new Vector2d(2, 2), new Vector2d(10, 10));
        WorldMap map = new RectangularMap(5, 5);
        // when
        Simulation simulation = new Simulation(positions, directions, map);
        simulation.run();
        // then
        assertEquals(1, simulation.getAnimals().size());
        Animal animal = simulation.getAnimals().getFirst();
        assertTrue(animal.isAt(new Vector2d(3, 3)));
    }


    @Test
    void shouldHandleEmptyInput() throws UnsupportedParameterException {
        // given
        String[] args = {};
        List<MoveDirection> directions = OptionsParser.parse(args);
        List<Vector2d> positions = List.of(new Vector2d(2, 2));
        WorldMap map = new RectangularMap(5, 5);
        // when
        Simulation simulation = new Simulation(positions, directions, map);
        simulation.run();
        // then
        Animal animal = simulation.getAnimals().getFirst();
        assertTrue(animal.isAt(new Vector2d(2, 2)));
        assertEquals("^", animal.toString());
    }


    @Test
    void shouldCorrectlyChangeOrientationTurningRight() throws UnsupportedParameterException {
        // given
        String[] args = {"r", "r", "r"};
        List<MoveDirection> directions = OptionsParser.parse(args);
        List<Vector2d> positions = List.of(new Vector2d(2, 2));
        WorldMap map = new RectangularMap(5, 5);
        // when
        Simulation simulation = new Simulation(positions, directions, map);
        simulation.run();
        // then
        Animal animal = simulation.getAnimals().getFirst();
        assertTrue(animal.isAt(new Vector2d(2, 2)));
        assertEquals("<", animal.toString());
    }

    @Test
    void shouldCorrectlyChangeOrientationTurningLeft() throws UnsupportedParameterException {
        // given
        String[] args = {"l", "l"};
        List<MoveDirection> directions = OptionsParser.parse(args);
        List<Vector2d> positions = List.of(new Vector2d(2, 2));
        WorldMap map = new RectangularMap(5, 5);
        // when
        Simulation simulation = new Simulation(positions, directions, map);
        simulation.run();
        // then
        Animal animal = simulation.getAnimals().getFirst();
        assertTrue(animal.isAt(new Vector2d(2, 2)));
        assertEquals("v", animal.toString());
    }

    @Test
    void shouldCorrectlyMoveForwardAndBackward() throws UnsupportedParameterException {
        // given
        String[] args = {"f", "r", "f", "b", "l", "b"};
        List<MoveDirection> directions = OptionsParser.parse(args);
        List<Vector2d> positions = List.of(new Vector2d(2, 2));
        WorldMap map = new RectangularMap(5, 5);
        // when
        Simulation simulation = new Simulation(positions, directions, map);
        simulation.run();
        // then
        Animal animal = simulation.getAnimals().getFirst();
        assertTrue(animal.isAt(new Vector2d(2, 2)));
        assertEquals("^", animal.toString());
    }

    @Test
    void shouldRespectUpperBoundaries() throws UnsupportedParameterException {
        // given
        String[] args = {"f", "f", "r", "f", "f"};
        List<MoveDirection> directions = OptionsParser.parse(args);
        List<Vector2d> positions = List.of(new Vector2d(3, 3));
        WorldMap map = new RectangularMap(5, 5);
        // when
        Simulation simulation = new Simulation(positions, directions, map);
        simulation.run();
        // then
        Animal animal = simulation.getAnimals().getFirst();
        assertTrue(animal.isAt(new Vector2d(4, 4)));
        assertEquals(">", animal.toString());
    }

    @Test
    void shouldRespecLowerBoundaries() throws UnsupportedParameterException {
        // given
        String[] args = {"b", "b", "b", "r", "b", "b", "b"};
        List<MoveDirection> directions = OptionsParser.parse(args);
        List<Vector2d> positions = List.of(new Vector2d(2, 2));
        WorldMap map = new RectangularMap(5, 5);
        // when
        Simulation simulation = new Simulation(positions, directions, map);
        simulation.run();
        // then
        Animal animal = simulation.getAnimals().getFirst();
        assertTrue(animal.isAt(new Vector2d(0, 0)));
        assertEquals(">", animal.toString());
    }
}
