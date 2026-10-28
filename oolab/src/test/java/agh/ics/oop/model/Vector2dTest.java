package agh.ics.oop.model;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class Vector2dTest {
    // equals()

    @Test
    void shouldBeTrueWhenComparingSameObject() {
        // given
        Vector2d vector = new Vector2d(1, 2);
        // when
        boolean result = vector.equals(vector);
        // then
        assertTrue(result);
    }

    @Test
    void shouldBeTrueWhenComparingVectorsWithSameCoordinates() {
        // given
        Vector2d v1 = new Vector2d(1, 2);
        Vector2d v2 = new Vector2d(1, 2);
        // when
        boolean result = v1.equals(v2);
        // then
        assertTrue(result);
    }

    @Test
    void shouldBeFalseWhenComparingVectorsWithDifferentCoordinates() {
        // given
        Vector2d v1 = new Vector2d(2, 1);
        Vector2d v2 = new Vector2d(1, 2);
        // when
        boolean result = v1.equals(v2);
        // then
        assertFalse(result);
    }

    @Test
    void shouldBeFalseWhenComparingWithNull() {
        // given
        Vector2d vector = new Vector2d(1, 2);
        // when
        boolean result = vector.equals(null);
        // then
        assertFalse(result);
    }

    @Test
    void shouldBeFalseWhenComparedToDifferentType() {
        // given
        Vector2d vector = new Vector2d(1, 2);
        String other = "(1, 2)";
        // when
        boolean result = vector.equals(other);
        // then
        assertFalse(result);
    }

    // toString()

    @Test
    void shouldConvertNormalToString() {
        // given
        Vector2d vector = new Vector2d(1, 2);
        // when
        String result = vector.toString();
        // then
        assertEquals("(1,2)", result);
    }

    @Test
    void shouldConvertNegativeToString() {
        // given
        Vector2d vector = new Vector2d(-1, -2);
        // when
        String result = vector.toString();
        // then
        assertEquals("(-1,-2)", result);
    }

    // precedes()

    @Test
    void shouldBeTrueWhenBothCoordinatesAreSmallerOrEqual() {
        // given
        Vector2d smaller = new Vector2d(1, 2);
        Vector2d larger = new Vector2d(3, 4);
        // when
        boolean result = smaller.precedes(larger);
        // then
        assertTrue(result);
    }

    @Test
    void shouldBeFalseWhenAnyCoordinateIsLarger() {
        // given
        Vector2d v1 = new Vector2d(1, 5);
        Vector2d v2 = new Vector2d(2, 4);
        // when
        boolean result = v1.precedes(v2);
        // then
        assertFalse(result);
    }

    @Test
    void shouldBeTrueWhenVectorsAreEqualInPrecedes() {
        // given
        Vector2d v1 = new Vector2d(2, 3);
        Vector2d v2 = new Vector2d(2, 3);

        // when
        boolean result = v1.precedes(v2);

        // then
        assertTrue(result);
    }

    // follows()

    @Test
    void shouldReturnTrueWhenBothCoordinatesAreLargerOrEqual() {
        // given
        Vector2d larger = new Vector2d(3, 4);
        Vector2d smaller = new Vector2d(1, 2);

        // when
        boolean result = larger.follows(smaller);

        // then
        assertTrue(result);
    }

    @Test
    void shouldReturnFalseWhenAnyCoordinateIsSmaller() {
        // given
        Vector2d v1 = new Vector2d(3, 1);
        Vector2d v2 = new Vector2d(2, 4);

        // when
        boolean result = v1.follows(v2);

        // then
        assertFalse(result);
    }

    @Test
    void shouldBeTrueWhenVectorsAreEqualInFollows() {
        // given
        Vector2d v1 = new Vector2d(2, 3);
        Vector2d v2 = new Vector2d(2, 3);

        // when
        boolean result = v1.precedes(v2);

        // then
        assertTrue(result);
    }

    // upperRight()

    @Test
    void shouldReturnUpperRightCornerOfTwoVectors() {
        // given
        Vector2d v1 = new Vector2d(2, 5);
        Vector2d v2 = new Vector2d(4, 2);

        // when
        Vector2d result = v1.upperRight(v2);

        // then
        assertEquals(new Vector2d(4, 5), result);
    }

    // lowerLeft()

    @Test
    void shouldReturnLowerLeftCornerOfTwoVectors() {
        // given
        Vector2d v1 = new Vector2d(2, 5);
        Vector2d v2 = new Vector2d(4, 2);

        // when
        Vector2d result = v1.lowerLeft(v2);

        // then
        assertEquals(new Vector2d(2, 2), result);
    }

    // add()

    @Test
    void shouldAddTwoVectorsCorrectly() {
        // given
        Vector2d v1 = new Vector2d(2, 5);
        Vector2d v2 = new Vector2d(4, 2);

        // when
        Vector2d result = v1.add(v2);

        // then
        assertEquals(new Vector2d(6, 7), result);
    }

    // subtract()
    @Test
    void shouldSubtractTwoVectorsCorrectly() {
        // given
        Vector2d v1 = new Vector2d(5, 5);
        Vector2d v2 = new Vector2d(4, 2);

        // when
        Vector2d result = v1.subtract(v2);

        // then
        assertEquals(new Vector2d(1, 3), result);
    }

    // opposite()

    @Test
    void shouldReturnOppositeVectorForPositiveValues() {
        // given
        Vector2d vector = new Vector2d(1, 2);

        // when
        Vector2d result = vector.opposite();

        // then
        assertEquals(new Vector2d(-1, -2), result);
    }

    @Test
    void shouldReturnOppositeVectorForNegativeValues() {
        // given
        Vector2d vector = new Vector2d(-1, -2);

        // when
        Vector2d result = vector.opposite();

        // then
        assertEquals(new Vector2d(1, 2), result);
    }
}