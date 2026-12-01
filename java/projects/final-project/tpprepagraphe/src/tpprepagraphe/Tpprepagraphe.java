/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tpprepagraphe;

import org.graphstream.algorithm.generator.Generator;
import org.graphstream.algorithm.generator.RandomGenerator;
import org.graphstream.graph.Graph;
import org.graphstream.graph.*;

import org.graphstream.graph.Node;
import org.graphstream.graph.implementations.SingleGraph;
import org.graphstream.algorithm.generator.*;
/**
 *
 * @author User
 */
public class Tpprepagraphe {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        	System.setProperty("org.graphstream.ui", "swing");
		GrapheFabrique graph = new GrapheFabrique();
//                graph.createPersonalGraph();
//                for (Node n : graphe.getNodeSet())
//                    n.setAttribute("ui.style","fill-color : blue ; size : 2 px;")
               	  //graph.createChaine(5);
               graph.createRandom(1, 10);
               // sur un sommet , parcourir les voisun
    }

}
