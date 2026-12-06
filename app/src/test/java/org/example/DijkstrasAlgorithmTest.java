package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DijkstrasAlgorithmTest {
    @Test void appHasAGreeting() {
        AdjacencyGraph<String> graph = new AdjacencyGraph<>();

        Vertex<String> a = graph.insertVertex("A");
        Vertex<String> b = graph.insertVertex("B");
        Vertex<String> c = graph.insertVertex("C");
        Vertex<String> d = graph.insertVertex("D");
        Vertex<String> e = graph.insertVertex("E");

        graph.insertEdge(a, c, 1);
        graph.insertEdge(c, b, 2);
        graph.insertEdge(b, d, 1);
        graph.insertEdge(d, e, 3);
        graph.insertEdge(a, b, 4);
        graph.insertEdge(c, d, 5);
        graph.insertEdge(b, e, 10);

        DijkstrasAlgorithm<String> da = new DijkstrasAlgorithm<>();   
        assertEquals(da.shortestPath(b, e, graph), 2);
    }
}
