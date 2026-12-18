package graph;

import java.util.Set;
import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.Collections;

public class ConcreteEdgesGraph<L> implements Graph<L> {

    // Representation
    private final Set<L> vertices = new HashSet<>();
    private final List<Edge<L>> edges = new ArrayList<>();

    // Add a vertex
    @Override
    public boolean add(L vertex) {
        if (vertex == null) {
            throw new IllegalArgumentException("Vertex cannot be null");
        }

        return vertices.add(vertex);
    }

    // Add, update, or remove an edge
    @Override
    public int set(L source, L target, int weight) {
        if (source == null || target == null) {
            throw new IllegalArgumentException("Vertices cannot be null");
        }

        if (weight < 0) {
            throw new IllegalArgumentException("Weight cannot be negative");
        }

        int oldWeight = 0;

        // Find and remove an existing edge
        for (int i = 0; i < edges.size(); i++) {
            Edge<L> edge = edges.get(i);

            if (edge.source.equals(source) &&
                edge.target.equals(target)) {

                oldWeight = edge.weight;
                edges.remove(i);
                break;
            }
        }

        // Weight zero means remove the edge
        if (weight > 0) {
            vertices.add(source);
            vertices.add(target);

            edges.add(new Edge<L>(source, target, weight));
        }

        return oldWeight;
    }

    // Remove a vertex and all its connected edges
    @Override
    public boolean remove(L vertex) {
        if (!vertices.remove(vertex)) {
            return false;
        }

        edges.removeIf(edge ->
            edge.source.equals(vertex) ||
            edge.target.equals(vertex)
        );

        return true;
    }

    // Return all vertices
    @Override
    public Set<L> vertices() {
        return Collections.unmodifiableSet(
            new HashSet<L>(vertices)
        );
    }

    // Return all sources connected to a target
    @Override
    public Map<L, Integer> sources(L target) {
        Map<L, Integer> result = new HashMap<>();

        for (Edge<L> edge : edges) {
            if (edge.target.equals(target)) {
                result.put(edge.source, edge.weight);
            }
        }

        return Collections.unmodifiableMap(result);
    }

    // Return all targets connected from a source
    @Override
    public Map<L, Integer> targets(L source) {
        Map<L, Integer> result = new HashMap<>();

        for (Edge<L> edge : edges) {
            if (edge.source.equals(source)) {
                result.put(edge.target, edge.weight);
            }
        }

        return Collections.unmodifiableMap(result);
    }

    // Edge class
    private static class Edge<L> {
        private final L source;
        private final L target;
        private final int weight;

        private Edge(L source, L target, int weight) {
            this.source = source;
            this.target = target;
            this.weight = weight;
        }

        @Override
        public String toString() {
            return source + " -> " + target + " : " + weight;
        }
    }

    // String representation
    @Override
    public String toString() {
        return "Vertices: " + vertices + ", Edges: " + edges;
    }
}