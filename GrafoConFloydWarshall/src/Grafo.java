import java.util.*;

public class Grafo {
    private Map<String, Map<String, Integer>> vertices;
    private static final int infinito = 999999;

    public Grafo() {
        vertices = new HashMap<>();
    }

    public void agregarVertice(String vertice){
        vertices.putIfAbsent(vertice, new HashMap<>());
    }

    public void agregarArista(String origen, String destino, int peso){
        vertices.get(origen).put(destino, peso);
    }

    public Map<String, Integer> obtenerAdyacente(String v){
        return vertices.get(v);
    }

    public void imprimir(){
        for(String vertice:vertices.keySet()){
            System.out.print(vertice + " -> ");
            for(Map.Entry<String, Integer> adyacente : vertices.get(vertice).entrySet()){
                System.out.print("(" + adyacente.getKey() + " , peso: " + adyacente.getValue() + ") ");
            }
            System.out.println();
        }
    }

    public void aplicarFloydWarshall(){
        Set<String> nombreVertices = vertices.keySet();
        List<String> listaVertices = new ArrayList<>(nombreVertices);
        //Collections.sort(listaVertices);
        int numVertices = listaVertices.size();

        int[][] distancias = new int[numVertices][numVertices]; // Inicializar la matriz de adyacencia

        for(int i=0; i<numVertices; i++){ //Rellenar la matríz de adyacencia
            for(int j=0; j<numVertices; j++){
                String origen = listaVertices.get(i);
                String destino = listaVertices.get(j);
                if(i==j){
                    distancias[i][j] = 0;
                } else if (vertices.get(origen).containsKey(destino)) {
                    distancias[i][j] = vertices.get(origen).get(destino);
                } else {
                    distancias[i][j] = infinito;
                }
            }
        }

        //Lógica del algoritmo
        for(int k=0; k<numVertices; k++){ //vértice intermedio
            for(int i=0; i<numVertices; i++){ //vértice de origen
                for(int j=0; j<numVertices; j++){ //vértice de destino
                    if(distancias[i][k]!=infinito && distancias[k][j]!=infinito){
                        int nuevaDistancia = distancias[i][k]+distancias[k][j];
                        if(nuevaDistancia<distancias[i][j]){
                            distancias[i][j] = nuevaDistancia;
                        }
                    }
                }
            }
        }
        imprimirMatrizDistancias(distancias, listaVertices);
    }

    private void imprimirMatrizDistancias(int[][] distancias, List<String> listaVertices) {
        // Imprimir encabezados de columna
        System.out.printf("%-5s", " ");
        for (String v : listaVertices) {
            System.out.printf("%-5s", v);
        }
        System.out.println();

        // Imprimir cuerpo de la matriz
        for (int i = 0; i < distancias.length; i++) {
            System.out.printf("%-5s", listaVertices.get(i)); // Encabezado de fila
            for (int j = 0; j < distancias[i].length; j++) {
                if (distancias[i][j] == infinito) {
                    System.out.printf("%-5s", "INF");
                } else {
                    System.out.printf("%-5d", distancias[i][j]);
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Grafo grafo = new Grafo();
        grafo.agregarVertice("A");
        grafo.agregarVertice("B");
        grafo.agregarVertice("C");
        grafo.agregarVertice("D");
        grafo.agregarArista("A", "B", 3);
        grafo.agregarArista("A", "D", 7);
        grafo.agregarArista("B", "A", 8);
        grafo.agregarArista("B", "C", 2);
        grafo.agregarArista("C", "A", 5);
        grafo.agregarArista("C", "D", 1);
        grafo.agregarArista("D", "A", 2);
        grafo.imprimir();
        grafo.aplicarFloydWarshall();
    }
}
