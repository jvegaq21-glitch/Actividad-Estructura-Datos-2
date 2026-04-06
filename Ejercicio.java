import java.util.*; 

public class Ejercicio {
    
    class Arista implements Comparable<Arista>{
        int origen, destino, peso; 

        public Arista(int origen, int destino, int peso){
            this.origen = origen; 
            this.destino = destino; 
            this.peso = peso; 
        }
        //Ordenar por peso 
        @Override
        public int compareTo(Arista otra){ 
            return this.peso - otra.peso;
        }

        @Override
        public String toString(){ 
            return origen + " -- " + destino + " : " + peso;
        }
    }
    //Estructura para el grafo
    private Map<Integer, List<Arista>> adyacencia;
    private List<Arista> aristas;  

    //Constructor
    public Grafo(){
        adyacencia = new HashMap<>();
        aristas = new ArrayList<>();
    }

    //Agregar nodo 
    public void agregarNodo(int nodo){
        adyacencia.putIfAbsent(nodo, new ArrayList<>());
    }

    //Agregar Arista
    public void agregarArista(int origen, int destino, int peso){
        agregarNodo(origen);
        agregarNodo(destino);

        adyacencia.get(origen).add(new Arista(origen, destino, peso));
        adyacencia.get(destino).add(new Arista(destino, origen, peso));

        //Solo una para Kruskal
    arista.add(new Arista(origen, destino, peso));
    }
    
    //Obtener arista
    public List<Arista> obtenerAristas(){
        return aristas;
}

//Mostrar Grafo
    public void mostrarGrafo(){
        for(Map.Entry<Integer, List<Arista>> entry : adyacencia.entrySet()){
            int nodo = entry.getKey();
            List<Arista> aristas = entry.getValue();
            System.out.println("Nodo " + nodo + ":");
            for(Arista arista : aristas){
                System.out.println("  " + arista);
            }
        }
}

//================
//KRUSKAL
//================
public void Kruskal(){
    //Lista para arbol minimo
    List<Arista> resultado = new ArrayList<>();
    //Ordenar aristas por peso
    Collections.sort(aristas);
    //Estructura para Union-Find
    Map<Integer, Integer> padre = new HashMap<>();
    //Inicializar Union-Find
    for (int nodo : adyacencia.keySet()){
        padre.put(nodo, nodo);
    }

    //Recorrer aristas 
    for(Arista arista : aristas){
        int raiz1 = encontrar(padre, arista.origen);
        int raiz2 = encontrar(padre, arista.destino);

        //Si no forman ciclo
        if(raiz1 != raiz2){
            resultado.add(arista);
            union(padre, raiz1, raiz2);
        }
    }
// Mostrar resultado
        System.out.println("\nÁrbol de Expansión Mínima (Kruskal):");
        int costoTotal = 0;

        for (Arista a : resultado) {
            System.out.println(a);
            costoTotal += a.peso;
        }

        System.out.println("Costo total: " + costoTotal);
    }

    // Find (buscar raíz)
    private int find(Map<Integer, Integer> padre, int nodo) {
        if (padre.get(nodo) != nodo) {
            padre.put(nodo, find(padre, padre.get(nodo))); // compresión
        }
        return padre.get(nodo);
    }

    // Union (unir conjuntos)
    private void union(Map<Integer, Integer> padre, int a, int b) {
        int raizA = find(padre, a);
        int raizB = find(padre, b);
        padre.put(raizA, raizB);
    }

    // =========================
    // MAIN DE PRUEBA
    // =========================
    public static void main(String[] args) {
        Grafo grafo = new Grafo();

        grafo.agregarArista(1, 2, 4);
        grafo.agregarArista(1, 3, 2);
        grafo.agregarArista(2, 3, 5);
        grafo.agregarArista(2, 4, 10);
        grafo.agregarArista(3, 4, 3);

        System.out.println("Grafo:");
        grafo.mostrarGrafo();

        grafo.kruskal();
    }
}
