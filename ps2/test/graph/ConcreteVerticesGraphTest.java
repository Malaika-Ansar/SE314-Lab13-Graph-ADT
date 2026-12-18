/*
 * Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package graph;

import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Tests for ConcreteVerticesGraph.
 *
 * This class runs the GraphInstanceTest tests against ConcreteVerticesGraph,
 * as well as tests for that particular implementation.
 */
public class ConcreteVerticesGraphTest extends GraphInstanceTest {

    /*
     * Provide a ConcreteVerticesGraph for tests in GraphInstanceTest.
     */
    @Override
    public Graph<String> emptyInstance() {
        return new ConcreteVerticesGraph<String>();
    }

    /*
     * Testing ConcreteVerticesGraph...
     */

    // Testing strategy for ConcreteVerticesGraph.toString()
    // Checks that the string representation is not null.

    @Test
    public void testToString() {
        ConcreteVerticesGraph<String> graph =
                new ConcreteVerticesGraph<String>();

        assertNotNull(graph.toString());
    }

    /*
     * Testing Vertex...
     */

    // The Vertex class is private in our implementation,
    // so its operations are tested through Graph methods.
}