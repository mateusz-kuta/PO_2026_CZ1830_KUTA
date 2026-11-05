package agh.ics.oop;
import agh.ics.oop.model.Animal;
import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.Vector2d;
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
        List<Vector2d> positions = List.of(new Vector2d(2, 2));
        // when
        Simulation simulation = new Simulation(positions, directions);
        simulation.run();
        // then
        Animal animal = simulation.animals.getFirst();
        assertTrue(animal.isAt(new Vector2d(2, 3)));
        assertEquals("(2,3) Wschód", animal.toString());
    }

    @Test
    void shouldHandleEmptyInput() {
        // given
        String[] args = {};
        List<MoveDirection> directions = OptionsParser.parse(args);
        List<Vector2d> positions = List.of(new Vector2d(2, 2));
        // when
        Simulation simulation = new Simulation(positions, directions);
        simulation.run();
        // then
        Animal animal = simulation.animals.getFirst();
        assertTrue(animal.isAt(new Vector2d(2, 2)));
        assertEquals("(2,2) Północ", animal.toString());
    }

    @Test
    void shouldCorrectlyChangeOrientationTurningRight() {
        // given
        String[] args = {"r", "r", "r"};
        List<MoveDirection> directions = OptionsParser.parse(args);
        List<Vector2d> positions = List.of(new Vector2d(2, 2));
        // when
        Simulation simulation = new Simulation(positions, directions);
        simulation.run();
        // then
        Animal animal = simulation.animals.getFirst();
        assertTrue(animal.isAt(new Vector2d(2, 2)));
        assertEquals("(2,2) Zachód", animal.toString());
    }

    @Test
    void shouldCorrectlyChangeOrientationTurningLeft() {
        // given
        String[] args = {"l", "l"};
        List<MoveDirection> directions = OptionsParser.parse(args);
        List<Vector2d> positions = List.of(new Vector2d(2, 2));
        // when
        Simulation simulation = new Simulation(positions, directions);
        simulation.run();
        // then
        Animal animal = simulation.animals.getFirst();
        assertTrue(animal.isAt(new Vector2d(2, 2)));
        assertEquals("(2,2) Południe", animal.toString());
    }

    @Test
    void shouldCorrectlyMoveForwardAndBackward() {
        // given
        String[] args = {"f", "r", "f", "b", "l", "b"};
        List<MoveDirection> directions = OptionsParser.parse(args);
        List<Vector2d> positions = List.of(new Vector2d(2, 2));
        // when
        Simulation simulation = new Simulation(positions, directions);
        simulation.run();
        // then
        Animal animal = simulation.animals.getFirst();
        assertTrue(animal.isAt(new Vector2d(2, 2)));
        assertEquals("(2,2) Północ", animal.toString());
    }

    @Test
    void shouldRespectUpperBoundaries() {
        // given
        String[] args = {"f", "f", "r", "f", "f"};
        List<MoveDirection> directions = OptionsParser.parse(args);
        List<Vector2d> positions = List.of(new Vector2d(3, 3));
        // when
        Simulation simulation = new Simulation(positions, directions);
        simulation.run();
        // then
        Animal animal = simulation.animals.getFirst();
        assertTrue(animal.isAt(new Vector2d(4, 4)));
        assertEquals("(4,4) Wschód", animal.toString());
    }

    @Test
    void shouldRespecLowerBoundaries() {
        // given
        String[] args = {"b", "b", "b", "r", "b", "b", "b"};
        List<MoveDirection> directions = OptionsParser.parse(args);
        List<Vector2d> positions = List.of(new Vector2d(2, 2));
        // when
        Simulation simulation = new Simulation(positions, directions);
        simulation.run();
        // then
        Animal animal = simulation.animals.getFirst();
        assertTrue(animal.isAt(new Vector2d(0, 0)));
        assertEquals("(0,0) Wschód", animal.toString());
    }


}
