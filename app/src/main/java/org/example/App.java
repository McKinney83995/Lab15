package org.example;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.PriorityQueue;

public class App {
    public static void main(String[] args) {
        DijkstrasAlgorithm<String> da;
        AdjacencyGraph<String> graph = new AdjacencyGraph<>();

        Vertex<String> a = graph.insertVertex("A");
        Vertex<String> b = graph.insertVertex("B");
        Vertex<String> c = graph.insertVertex("C");
        Vertex<String> d = graph.insertVertex("D");
        Vertex<String> e = graph.insertVertex("E");
        Vertex<String> f = graph.insertVertex("F");

        graph.insertEdge(a, c, 7);
        graph.insertEdge(a, f, 3);
        graph.insertEdge(b, d, 3);
        graph.insertEdge(c, b, 2);
        graph.insertEdge(d, e, 3);
        graph.insertEdge(f, a, 5);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(a, e, graph);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(a, c, graph);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(a, f, graph);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(e, f, graph);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(e, a, graph);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(e, a, graph);

        graph.insertEdge(a, b, 4);
        graph.insertEdge(c, d, 5);
        graph.insertEdge(e, c, 3);
        graph.insertEdge(b, f, 1);
        graph.insertEdge(d, f, 8);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(a, e, graph);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(a, c, graph);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(a, f, graph);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(e, f, graph);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(e, a, graph);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(e, a, graph);

        Vertex<String> g = graph.insertVertex("G");
        Vertex<String> h = graph.insertVertex("H");

        graph.insertEdge(b, g, 2);
        graph.insertEdge(h, e, 4);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(a, e, graph);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(a, c, graph);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(a, f, graph);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(e, f, graph);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(e, a, graph);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(e, a, graph);

        graph.insertEdge(a, e, 100);
        graph.insertEdge(d, b, 4);
        graph.insertEdge(f, g, 3);
        graph.insertEdge(h, f, 9);
        graph.insertEdge(g, c, 1);
        graph.insertEdge(c, g, 1);
        graph.insertEdge(f, h, 4);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(a, e, graph);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(a, c, graph);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(a, f, graph);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(e, f, graph);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(e, a, graph);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(e, a, graph);

        Vertex<String> i = graph.insertVertex("I");
        Vertex<String> j = graph.insertVertex("J");
        graph.insertEdge(b, i, 1);
        graph.insertEdge(i, j, 2);
        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(a, e, graph);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(a, c, graph);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(a, f, graph);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(e, f, graph);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(e, a, graph);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(e, a, graph);

        graph.insertEdge(c, a, 8);
        graph.insertEdge(d, a, 5);
        graph.insertEdge(h, c, 1);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(a, e, graph);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(a, c, graph);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(a, f, graph);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(e, f, graph);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(e, a, graph);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(e, a, graph);

    }

    private void extraTest() {
        DijkstrasAlgorithm<String> da;
        AdjacencyGraph<String> graph = new AdjacencyGraph<>();

        graph = new AdjacencyGraph<>();

        Vertex<String> a = graph.insertVertex("A");
        Vertex<String> b = graph.insertVertex("B");
        Vertex<String> c = graph.insertVertex("C");
        Vertex<String> d = graph.insertVertex("D");
        Vertex<String> e = graph.insertVertex("E");

        graph.insertEdge(a, b, 10);
        graph.insertEdge(a, c, 1);
        graph.insertEdge(c, b, 2);
        graph.insertEdge(b, d, 1);
        graph.insertEdge(c, d, 8);
        graph.insertEdge(d, e, 3);
        graph.insertEdge(b, e, 20);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(a, e, graph);
        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(b, c, graph);

        graph = new AdjacencyGraph<>();
        a = graph.insertVertex("A");
        b = graph.insertVertex("B");
        c = graph.insertVertex("C");
        d = graph.insertVertex("D");
        e = graph.insertVertex("E");
        Vertex<String> f = graph.insertVertex("F");
        Vertex<String> g = graph.insertVertex("G");
        Vertex<String> h = graph.insertVertex("H");
        graph.insertEdge(a, b, 4);
        graph.insertEdge(a, c, 2);
        graph.insertEdge(b, c, 1);
        graph.insertEdge(b, d, 5);
        graph.insertEdge(c, b, 1);
        graph.insertEdge(c, d, 8);
        graph.insertEdge(c, e, 10);
        graph.insertEdge(d, e, 2);
        graph.insertEdge(d, f, 6);
        graph.insertEdge(d, h, 20);
        graph.insertEdge(e, f, 2);
        graph.insertEdge(e, g, 3);
        graph.insertEdge(f, g, 1);
        graph.insertEdge(g, h, 2);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(a, h, graph);
        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(c, h, graph);

        graph = new AdjacencyGraph<>();

        a = graph.insertVertex("A");
        b = graph.insertVertex("B");
        c = graph.insertVertex("C");
        d = graph.insertVertex("D");
        e = graph.insertVertex("E");

        graph.insertEdge(a, b, 2);
        graph.insertEdge(b, c, 3);
        graph.insertEdge(d, e, 1);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(a, e, graph);

        List<Vertex<String>> vertices = new ArrayList<>();
        graph = new AdjacencyGraph<>();

        for (int I = 0; I < 20; I++) {
            vertices.add(graph.insertVertex("V" + I));
        }

        graph.insertEdge(vertices.get(0), vertices.get(1), 4);
        graph.insertEdge(vertices.get(1), vertices.get(2), 6);
        graph.insertEdge(vertices.get(2), vertices.get(19), 3);
        graph.insertEdge(vertices.get(5), vertices.get(6), 2);
        graph.insertEdge(vertices.get(10), vertices.get(11), 8);
        graph.insertEdge(vertices.get(15), vertices.get(5), 4);
        graph.insertEdge(vertices.get(14), vertices.get(10), 6);
        graph.insertEdge(vertices.get(7), vertices.get(5), 3);
        graph.insertEdge(vertices.get(7), vertices.get(6), 2);
        graph.insertEdge(vertices.get(0), vertices.get(17), 8);

        da = new DijkstrasAlgorithm<>();
        da.shortestPathTest(vertices.get(0), vertices.get(19), graph);
    }
}

class DijkstrasAlgorithm<V> {
    class Walk implements Comparable<Walk> {
        int totalWeight; // so we can keep track of what path we should check first
        LinkedHashSet<Vertex<V>> steps; // to make sure we dont get stuck in a loop

        Walk(Edge<V> current) {
            steps = new LinkedHashSet<>();
            steps.addLast(current.getEnd()); // adds the very first edge to the hash set
            totalWeight = current.getWeight();
        }

        Walk(Edge<V> e, Walk past) {
            steps = new LinkedHashSet<>(past.steps);
            steps.addLast(e.getEnd());
            totalWeight = past.totalWeight + e.getWeight();
        }

        public boolean contains(Vertex<V> v) {
            return steps.contains(v);
        }

        public int getNumOfSteps() {
            return steps.size();
        }

        @Override
        public int compareTo(Walk a) {
            return Integer.compare(totalWeight, a.totalWeight);
        }
    }

    PriorityQueue<Walk> walks;

    public int shortestPath(Vertex<V> start, Vertex<V> end, AdjacencyGraph<V> graph) {
        if (graph.numVertices() < 1 || !graph.graphContainsKeys(start, end)) {
            System.out.println("Error --" + (graph.numVertices() < 1 ? " graph is empty"
                    : (" graph doesnt containt " + (graph.graphContainsKey(end) ? ("the start " + start.getValue())
                            : ("the end " + end.getValue())))));
            return -1;
        }

        walks = new PriorityQueue<>();

        for (Edge<V> edge : graph.getEdges(start)) {
            walks.add(new Walk(edge));
        }

        while (!walks.isEmpty()) {
            Walk step = walks.poll();
            if (step.contains(end))
                return step.getNumOfSteps();

            for (Edge<V> edge : graph.getEdges(step.steps.getLast())) {
                if (step.contains(edge.getEnd())) // if next vertex has already been visited
                    continue;

                walks.add(new Walk(edge, step));
            }
        }

        return -1;
    }

    public void shortestPathTest(Vertex<V> start, Vertex<V> end, AdjacencyGraph<V> graph) {
        long startTime = 0, endTime = 0, totalTime = 0;
        int trials = 1000000, steps = 0;

        for (int i = 0; i < trials; ++i) {
            startTime = System.nanoTime();
            steps = shortestPath(start, end, graph);
            endTime = System.nanoTime();
            totalTime += (endTime - startTime);
        }

        System.out.println("\nNumber of Vertices: " + graph.numVertices());
        System.out.println("Number of Edges: " + graph.numEdges());
        System.out.println("Average Execution Time (ns): " + totalTime / trials);
        System.out.println("Total Steps: " + steps);

    }

}