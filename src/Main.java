import java.io.*;
import java.util.*;

class Grafo {
    private Map<Integer, List<Integer>> adyacencia;

    public Grafo() {
        adyacencia = new HashMap<>();
    }

    // Crear nodo
    public void insertarNodo(int nodo) {
        adyacencia.putIfAbsent(nodo, new ArrayList<>());
    }

    // Insertar arista (evita duplicados)
    public void insertarArista(int origen, int destino) {
        if (!adyacencia.get(origen).contains(destino)) {
            adyacencia.get(origen).add(destino);
        }
        if (!adyacencia.get(destino).contains(origen)) {
            adyacencia.get(destino).add(origen); // No dirigido
        }
    }

    // Verificar si el grafo está vacío
    public boolean estaVacio() {
        return adyacencia.isEmpty();
    }

    // Buscar un nodo
    public boolean buscarNodo(int nodo) {
        return adyacencia.containsKey(nodo);
    }

    // Recorrido en Amplitud (BFS)
    public void bfs(int inicio) {
        Set<Integer> visitados = new HashSet<>();
        Queue<Integer> cola = new LinkedList<>();
        cola.add(inicio);
        visitados.add(inicio);

        System.out.print("Recorrido BFS: ");
        while (!cola.isEmpty()) {
            int actual = cola.poll();
            System.out.print(actual + " ");

            for (int vecino : adyacencia.get(actual)) {
                if (!visitados.contains(vecino)) {
                    cola.add(vecino);
                    visitados.add(vecino);
                }
            }
        }
        System.out.println();
    }

    // Recorrido en Profundidad (DFS)
    public void dfs(int inicio) {
        Set<Integer> visitados = new HashSet<>();
        System.out.print("Recorrido DFS: ");
        dfsRecursivo(inicio, visitados);
        System.out.println();
    }

    private void dfsRecursivo(int nodo, Set<Integer> visitados) {
        visitados.add(nodo);
        System.out.print(nodo + " ");

        for (int vecino : adyacencia.get(nodo)) {
            if (!visitados.contains(vecino)) {
                dfsRecursivo(vecino, visitados);
            }
        }
    }

    // Construccion grafo desde matriz de adyacencia en archivo txt
    public static Grafo desdeMatriz(String rutaArchivo) throws IOException {
        Grafo grafo = new Grafo();
        BufferedReader br = new BufferedReader(new FileReader(rutaArchivo));

        List<int[]> filas = new ArrayList<>();
        String linea;
        while ((linea = br.readLine()) != null) {
            String[] partes = linea.trim().split("\\s+");
            int[] fila = Arrays.stream(partes).mapToInt(Integer::parseInt).toArray();
            filas.add(fila);
        }
        br.close();

        int n = filas.size();

        // Insertar nodos
        for (int i = 0; i < n; i++) {
            grafo.insertarNodo(i + 1);
        }

        // Insertar aristas (solo j > i para evitar duplicados en no dirigido)
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (filas.get(i)[j] == 1) {
                    grafo.insertarArista(i + 1, j + 1);
                }
            }
        }
        return grafo;
    }
}

public class Main {
    public static void main(String[] args) {
        try {
            // Crear grafo desde archivo matriz.txt
            Grafo grafo = Grafo.desdeMatriz("matriz.txt");

            // Verificaciones
            System.out.println("¿El grafo está vacío? " + grafo.estaVacio());
            System.out.println("¿Existe el nodo 3? " + grafo.buscarNodo(3));

            // Recorridos
            grafo.bfs(1);
            grafo.dfs(1);

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}
