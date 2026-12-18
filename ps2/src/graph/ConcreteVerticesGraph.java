package graph;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.Collections;

public class ConcreteVerticesGraph<L> implements Graph<L> {

    // Representation
    private final List<Vertex<L>> vertices = new ArrayList<>();

    // Find a vertex by its label
    private Vertex<L> findVertex(L label) {
        for (Vertex<L> vertex : vertices) {
            if (vertex.label.equals(label)) {
                return vertex;
            }
        }

        return null;
    }

    // Add a vertex
    @Override
    public boolean add(L vertex) {
        if (vertex == null) {
            throw new IllegalArgumentException("Vertex cannot be null");
        }

        if (findVertex(vertex) != null) {
            return false;
        }

        vertices.add(new Vertex<L>(vertex));
        return true;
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

        Vertex<L> sourceVertex = findVertex(source);
        Vertex<L> targetVertex = findVertex(target);

        int oldWeight = 0;

        if (sourceVertex != null &&
            sourceVertex.targets.containsKey(target)) {

            oldWeight = sourceVertex.targets.get(target);
        }

        // Weight zero removes the connection
        if (weight == 0) {
            if (sourceVertex != null) {
                sourceVertex.targets.remove(target);
            }

            return oldWeight;
        }

        // Create missing vertices
        if (sourceVertex == null) {
            sourceVertex = new Vertex<L>(source);
            vertices.add(sourceVertex);
        }

        if (targetVertex == null) {
            targetVertex = findVertex(target);

            if (targetVertex == null) {
                vertices.add(new Vertex<L>(target));
            }
        }

        // Update the outgoing connection
        sourceVertex.targets.put(target, weight);

        return oldWeight;
    }

    // Remove a vertex and all incoming/outgoing connections
    @Override
    public boolean remove(L vertex) {
        Vertex<L> removedVertex = findVertex(vertex);

        if (removedVertex == null) {
            return false;
        }

        vertices.remove(removedVertex);

        // Remove incoming connections from other vertices
        for (Vertex<L> current : vertices) {
            current.targets.remove(vertex);
        }

        return true;
    }

    // Return all vertex labels
    @Override
    public java.util.Set<L> vertices() {
        java.util.Set<L> result = new java.util.HashSet<>();

        for (Vertex<L> vertex : vertices) {
            result.add(vertex.label);
        }

        return Collections.unmodifiableSet(result);
    }

    // Find all sources connected to a target
    @Override
    public Map<L, Integer> sources(L target) {
        Map<L, Integer> result = new HashMap<>();

        for (Vertex<L> vertex : vertices) {
            if (vertex.targets.containsKey(target)) {
                result.put(
                    vertex.label,
                    vertex.targets.get(target)
                );
            }
        }

        return Collections.unmodifiableMap(result);
    }

    // Return the outgoing connections of a source
    @Override
    public Map<L, Integer> targets(L source) {
        Vertex<L> vertex = findVertex(source);

        if (vertex == null) {
            return Collections.emptyMap();
        }

        return Collections.unmodifiableMap(
            new HashMap<L, Integer>(vertex.targets)
        );
    }

    // Vertex class
    private static class Vertex<L> {
        private final L label;
        private final Map<L, Integer> targets = new HashMap<>();

        private Vertex(L label) {
            this.label = label;
        }

        @Override
        public String toString() {
            return label + " -> " + targets;
        }
    }

    // String representation
    @Override
    public String toString() {
        return "Vertices: " + vertices;
    }
}