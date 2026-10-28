package agh.ics.oop;
import agh.ics.oop.model.MoveDirection;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class OptionsParserTest {
    @Test
    void shouldParseValidDirections() {
        // given
        String[] args = {"f", "b", "r", "l"};
        MoveDirection[] expected = {
                MoveDirection.FORWARD,
                MoveDirection.BACKWARD,
                MoveDirection.RIGHT,
                MoveDirection.LEFT
        };
        // when
        MoveDirection[] result = OptionsParser.parse(args);
        // then
        assertArrayEquals(expected, result);
    }

    @Test
    void shouldReturnEmptyArrayForEmptyArgs() {
        // given
        String[] args = {};
        MoveDirection[] expected = {};
        // when
        MoveDirection[] result = OptionsParser.parse(args);
        // then
        assertArrayEquals(expected, result);
    }

    @Test
    void shouldIgnoreInvalidInputs() {
        // given
        String[] args = {"f", "asd", "b", "123", "r", " ", "x", "l"};
        MoveDirection[] expected = {
                MoveDirection.FORWARD,
                MoveDirection.BACKWARD,
                MoveDirection.RIGHT,
                MoveDirection.LEFT
        };
        // when
        MoveDirection[] result = OptionsParser.parse(args);
        // then
        assertArrayEquals(expected, result);
    }
}
