package agh.ics.oop;
import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.UnsupportedParameterException;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


public class OptionsParserTest {

    @Test
    void shouldParseValidDirections() throws UnsupportedParameterException {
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
    void shouldReturnEmptyArrayForEmptyArgs() throws UnsupportedParameterException {
        // given
        String[] args = {};
        List<MoveDirection> expected = List.of();
        // when
        List<MoveDirection> result = OptionsParser.parse(args);
        // then
        assertEquals(expected, result);
    }

    @Test
    void shouldThrowOnInvalidParameter() {
        // given
        String[] args = {"f", "asd", "b", "123", "r", " ", "x", "l"};
        // when & then
        UnsupportedParameterException exception = assertThrows(
                UnsupportedParameterException.class,
                () -> OptionsParser.parse(args)
        );
        assertEquals("Unsupported parameter: asd", exception.getMessage());
    }
}
