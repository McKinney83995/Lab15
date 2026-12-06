package org.example;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Objects;

public class AdjacencyGraph<V> { // nodes, edges, and weights

    private HashMap<Vertex<V>, LinkedHashSet<Edge<V>>> graph = new HashMap<>(); //adjacency list

    public int numVertices() {
        return graph.size();
    }

    public int numEdges() {
        int numEdges = 0;
        for (LinkedHashSet<Edge<V>> edges : graph.values()) //for each vertice
            numEdges += edges.size(); //add the number of edges they have to the total

        return numEdges;
    }

    public Vertex<V> insertVertex(V x) {
        Vertex<V> v = new Vertex<>(x);
        graph.put(v, new LinkedHashSet<>());
        return v;
    }

    public Edge<V> insertEdge(Vertex<V> u, Vertex<V> v, int x) {
        if (!graphContainsKeys(u, v)) //sanity check -- are both of the vertices in the graph
            return null;

        Edge<V> newEdge = new Edge<>(x, v); 
        graph.get(u).add(newEdge);
        return newEdge;
    }

    public Vertex<V> getVertex(V v) {
        if (!graph.containsKey(new Vertex<V>(v)))
            return null;

        for (Vertex<V> vert : graph.keySet()) {
            if (vert.getValue() == v)
                return vert;
        }

        return null;
    }

     public Edge<V> getEdge(Vertex<V> u, Vertex<V> v) {// Returns the edge from vertex u to vertex v, if one exists;
        // otherwise return null.
        if (!graphContainsKeys(v, u))
            return null;

        if (vertexContainsValue(u, v))
            for (Edge<V> edge : graph.get(u)) {
                if (edge.equals(v))
                    return edge;
            }

        return null;
    }

    public void removeVertex(Vertex<V> v) {
        for (LinkedHashSet<Edge<V>> edges : graph.values()) // removes any instances of the vertex from other vertices edges
            edges.removeIf(edge -> edge.getEnd().equals(v));

        graph.remove(v);
        return;
    }

    public LinkedHashSet<Edge<V>> getEdges(Vertex<V> v) { //returns all the outgoing edges for a vertice
        if (!graphContainsKey(v))
            return null;

        return graph.get(v);
    }

    public int getVertexDegree(Vertex<V> v) { 
        if (!graph.containsKey(v)) //sanity check -- does the graph even contain the key
            return -1;

        return graph.get(v).size();
    }

    public boolean graphContainsKeys(Vertex<V> v, Vertex<V> u) { //helper function to see if both verts are in graph
        return graph.containsKey(v) && graph.containsKey(u); 
    }

    public boolean graphContainsKey(Vertex<V> v) { //helper function to make sure a single vert is in graph
        return graph.containsKey(v);
    }

    public boolean vertexContainsValue(Vertex<V> u, Vertex<V> v) {
        return graph.get(u).contains(new Edge<V>(0, v));
    }

}

class Vertex<V> {
    private final V value;

    Vertex(V v) {
        value = v;
    }

    public V getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) { //overrides equals so the hashcode is based on unique value
        if (this == o)
            return true;
        if (o instanceof Vertex u)
            return value == u.value;
        if (o instanceof Edge u)
            return value == u.getEnd().value;
        return false;
    }

    @Override
    public int hashCode() { //overrides hashcode so that vertexes are stored based on their values
        return Objects.hash(value);
    }

}

class Edge<V> {
    private final int weight;
    Vertex<V> end;

    Edge(int w, Vertex<V> v) {
        weight = w;
        end = v;
    }

    public int getWeight() {
        return weight;
    }

    public Vertex<V> getEnd() {
        return end;
    }

    @Override
    public boolean equals(Object o) { //overrides equals for the sake of the hashmap
        if (this == o)
            return true;
        if (o instanceof Edge u)
            return end.equals(u.getEnd());
        else if (o instanceof Vertex u)
            return end.equals(u);
        return false;
    }

    @Override
    public int hashCode() { //overrides hashcode for the sake of the hashmap
        return Objects.hash(end);
    }

}