
package com.mycompany.treedatastructure;
import java.util.ArrayList; // Importa la clase ArrayList para listas dinámicas
import java.util.List; // Importa la interfaz List

// Node structure for tree
class Node {
    int data; // Variable para almacenar el valor del nodo
    List<Node> children; // Lista de hijos del nodo

    Node(int x) { // Constructor de la clase Node
        data = x; // Asigna el valor recibido al nodo
        children = new ArrayList<>(); // Inicializa la lista de hijos
    }
}

public class TreeDataStructure {
    // Function to add a child to a node
    static void addChild(Node parent, Node child) { // Método para agregar un hijo a un nodo padre
        parent.children.add(child); // Añade el nodo hijo a la lista de hijos del padre
    }

    // Function to print parents of each node
    static void printParents(Node node, Node parent) { // Método para imprimir el padre de cada nodo
        if (parent == null) // Si el nodo no tiene padre (es la raíz)
            System.out.println(node.data + " -> NULL"); // Imprime que no tiene padre
        else // Si sí tiene padre
            System.out.println(node.data + " -> " + parent.data); // Imprime el valor del nodo y su padre

        for (Node child : node.children) // Recorre todos los hijos del nodo actual
            printParents(child, node); // Llama recursivamente pasando el nodo actual como padre
    }

    // Function to print children of each node
    static void printChildren(Node node) { // Método para imprimir los hijos de cada nodo
        System.out.print(node.data + " -> "); // Imprime el nodo actual
        for (Node child : node.children) // Recorre los hijos del nodo
            System.out.print(child.data + " "); // Imprime cada hijo
        System.out.println(); // Salto de línea

        for (Node child : node.children) // Recorre nuevamente los hijos
            printChildren(child); // Llamada recursiva para cada hijo
    }

    // Function to print leaf nodes
    static void printLeafNodes(Node node) { // Método para imprimir los nodos hoja
        if (node.children.isEmpty()) { // Si el nodo no tiene hijos
            System.out.print(node.data + " "); // Imprime el nodo hoja
            return; // Termina la ejecución para este nodo
        }
        for (Node child : node.children) // Recorre los hijos
            printLeafNodes(child); // Llama recursivamente para buscar hojas
    }

    // Function to print degrees of each node 
    static void printDegrees(Node node, Node parent) { // Método para imprimir el grado de cada nodo
        int degree = node.children.size(); // El grado inicial es el número de hijos
        if (parent != null) // Si el nodo no es la raíz
            degree++; // Se suma 1 por la conexión con el padre
        System.out.println(node.data + " -> " + degree); // Imprime el nodo y su grado

        for (Node child : node.children) // Recorre los hijos
            printDegrees(child, node); // Llamada recursiva pasando el nodo actual como padre
    }

    public static void main(String[] args) { // Método principal
        // Creating nodes
        Node root = new Node(1); // Crea el nodo raíz con valor 1
        Node n2 = new Node(2); // Crea un nodo con valor 2
        Node n3 = new Node(3); // Crea un nodo con valor 3
        Node n4 = new Node(4); // Crea un nodo con valor 4
        Node n5 = new Node(5); // Crea un nodo con valor 5

        // Constructing tree
        addChild(root, n2); // Añade n2 como hijo de root
        addChild(root, n3); // Añade n3 como hijo de root
        addChild(n2, n4); // Añade n4 como hijo de n2
        addChild(n2, n5); // Añade n5 como hijo de n2

        System.out.println("Parents of each node:"); // Imprime título
        printParents(root, null); // Llama a la función para imprimir padres

        System.out.println("Children of each node:"); // Imprime título
        printChildren(root); // Llama a la función para imprimir hijos

        System.out.print("Leaf nodes: "); // Imprime título en la misma línea
        printLeafNodes(root); // Llama a la función para imprimir nodos hoja
        System.out.println(); // Salto de línea

        System.out.println("Degrees of nodes:"); // Imprime título
        printDegrees(root, null); // Llama a la función para imprimir grados
    }
}