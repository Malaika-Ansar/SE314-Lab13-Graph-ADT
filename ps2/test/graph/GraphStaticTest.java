package graph;

import static org.junit.Assert.*;

import java.util.Collections;
import org.junit.Test;

public class GraphStaticTest {

    @Test(expected = AssertionError.class)
    public void testAssertionsEnabled() {
        assert false;
    }

    @Test
    public void testEmptyVerticesEmpty() {
        assertEquals(
            "Expected empty graph to have no vertices",
            Collections.emptySet(),
            Graph.<String>empty().vertices()
        );
    }

    @Test
    public void testEmptyGraphWithIntegerLabels() {
        assertEquals(
            Collections.emptySet(),
            Graph.<Integer>empty().vertices()
        );
    }

    @Test
    public void testEmptyGraphWithBooleanLabels() {
        assertEquals(
            Collections.emptySet(),
            Graph.<Boolean>empty().vertices()
        );
    }
}