package agh.ics.oop;
import agh.ics.oop.model.MoveDirection;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class OptionsParserTest {

    @Test
    void shouldParseValidDirections() {
        // given
        String[] args = {"f", "b", "r", "l"};
        List<MoveDirection> expected = List.of(
                MoveDirection.FORWARD,
                MoveDirection.BACKWARD,
                MoveDirection.RIGHT,
                MoveDirection.LEFT
        );
        // when
        List<MoveDirection> result = OptionsParser.parse(args);
        // then
        assertEquals(expected, result);
    }

    @Test
    void shouldReturnEmptyArrayForEmptyArgs() {
        // given
        String[] args = {};
        List<MoveDirection> expected = List.of();
        // when
        List<MoveDirection> result = OptionsParser.parse(args);
        // then
        assertEquals(expected, result);
    }

    @Test
    void shouldIgnoreInvalidInputs() {
        // given
        String[] args = {"f", "asd", "b", "123", "r", " ", "x", "l"};
        List<MoveDirection> expected = List.of(
                MoveDirection.FORWARD,
                MoveDirection.BACKWARD,
                MoveDirection.RIGHT,
                MoveDirection.LEFT
        );
        // when
        List<MoveDirection> result = OptionsParser.parse(args);
        // then
        assertEquals(expected, result);
    }
}
