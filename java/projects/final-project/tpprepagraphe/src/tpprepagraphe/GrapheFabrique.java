/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tpprepagraphe;
import org.graphstream.algorithm.generator.Generator;
import org.graphstream.algorithm.generator.RandomGenerator;
import org.graphstream.graph.Graph;
import org.graphstream.graph.implementations.SingleGraph;
import org.graphstream.graph.Graph;

/**
 *
 * @author User
 */
public class GrapheFabrique {
    public static Graph createPersonalGraph(){
        	Graph graph = new SingleGraph("Tutorial 1");
		graph.addNode("A");
		graph.addNode("B");
		graph.addNode("C");
                graph.addNode("D");
                graph.addNode("E");
		graph.addEdge("AB", "A", "B");
		graph.addEdge("BC", "B", "C");
		graph.addEdge("CD", "C", "D");
                graph.addEdge("DE", "D", "E");
                graph.addEdge("EA", "E", "A");
                graph.addEdge("DA", "D", "A");
                graph.display();
        return null;
    }
    public static void createChaine(int nb){
        Graph graph = new SingleGraph("Tutorial 2");
        for (int i = 0; i < nb; i++) {
            graph.addNode(Integer.toString(i));
            if (i > 0) {
                graph.addEdge(Integer.toString(i - 1) + "-" + Integer.toString(i),
                        Integer.toString(i - 1), Integer.toString(i));
            }

        graph.display();
    }
    }
    public static Graph createRandom(int nb, int avg) {
        Graph graph = new SingleGraph("RandomGraph");

        Generator gen = new RandomGenerator(avg);
        gen.addSink(graph);
        gen.begin();
        for (int i = 0; i < nb; i++)
            gen.nextEvents();
        gen.end();
          graph.display();
        return graph;
    }
    public void setAttribute(String nom,int valeur){
        Graph graph = new SingleGraph("css de merde");
        graph.setAttribute("ui.style", "fill-color: blue; ");

    }
}

