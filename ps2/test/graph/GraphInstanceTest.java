package graph;

import static org.junit.Assert.*;

import java.util.Map;
import java.util.Set;

import org.junit.Test;

public abstract class GraphInstanceTest {

    /**
     * Creates an empty graph for testing.
     */
    protected abstract Graph<String> emptyInstance();

    @Test
    public void testEmptyGraph() {
        Graph<String> graph = emptyInstance();

        assertTrue(graph.vertices().isEmpty());
    }

    @Test
    public void testAddVertex() {
        Graph<String> graph = emptyInstance();

        assertTrue(graph.add("A"));
        assertTrue(graph.vertices().contains("A"));
    }

    @Test
    public void testAddDuplicateVertex() {
        Graph<String> graph = emptyInstance();

        assertTrue(graph.add("A"));
        assertFalse(graph.add("A"));

        assertEquals(1, graph.vertices().size());
    }

    @Test
    public void testAddMultipleVertices() {
        Graph<String> graph = emptyInstance();

        graph.add("A");
        graph.add("B");
        graph.add("C");

        assertEquals(3, graph.vertices().size());
    }

    @Test
    public void testRemoveVertex() {
        Graph<String> graph = emptyInstance();

        graph.add("A");

        assertTrue(graph.remove("A"));
        assertFalse(graph.vertices().contains("A"));
    }

    @Test
    public void testRemoveNonExistingVertex() {
        Graph<String> graph = emptyInstance();

        assertFalse(graph.remove("A"));
    }

    @Test
    public void testSetEdge() {
        Graph<String> graph = emptyInstance();

        assertEquals(0, graph.set("A", "B", 5));

        assertEquals(Integer.valueOf(5), graph.targets("A").get("B"));
    }

    @Test
    public void testUpdateEdgeWeight() {
        Graph<String> graph = emptyInstance();

        graph.set("A", "B", 5);

        assertEquals(5, graph.set("A", "B", 10));

        assertEquals(Integer.valueOf(10), graph.targets("A").get("B"));
    }

    @Test
    public void testRemoveEdge() {
        Graph<String> graph = emptyInstance();

        graph.set("A", "B", 5);

        assertEquals(5, graph.set("A", "B", 0));

        assertFalse(graph.targets("A").containsKey("B"));
    }

    @Test
    public void testSetAutomaticallyAddsVertices() {
        Graph<String> graph = emptyInstance();

        graph.set("A", "B", 5);

        assertTrue(graph.vertices().contains("A"));
        assertTrue(graph.vertices().contains("B"));
    }

    @Test
    public void testTargets() {
        Graph<String> graph = emptyInstance();

        graph.set("A", "B", 5);
        graph.set("A", "C", 10);

        Map<String, Integer> targets = graph.targets("A");

        assertEquals(Integer.valueOf(5), targets.get("B"));
        assertEquals(Integer.valueOf(10), targets.get("C"));
    }

    @Test
    public void testSources() {
        Graph<String> graph = emptyInstance();

        graph.set("A", "C", 5);
        graph.set("B", "C", 10);

        Map<String, Integer> sources = graph.sources("C");

        assertEquals(Integer.valueOf(5), sources.get("A"));
        assertEquals(Integer.valueOf(10), sources.get("B"));
    }

    @Test
    public void testDirectedEdges() {
        Graph<String> graph = emptyInstance();

        graph.set("A", "B", 5);

        assertTrue(graph.targets("A").containsKey("B"));
        assertFalse(graph.targets("B").containsKey("A"));
    }

    @Test
    public void testRemovingVertexRemovesConnectedEdges() {
        Graph<String> graph = emptyInstance();

        graph.set("A", "B", 5);
        graph.set("C", "B", 10);

        graph.remove("B");

        assertFalse(graph.targets("A").containsKey("B"));
        assertFalse(graph.targets("C").containsKey("B"));
        assertFalse(graph.vertices().contains("B"));
    }
}