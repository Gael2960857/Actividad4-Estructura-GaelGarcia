package tarea4estructuragaelgarcia;
public class ArbolBinario<t>{
    class Nodo {
    int id;
    t nombre;
    Nodo hijoiz;
    Nodo hijode;

    public Nodo(int id, t empleado) {
        this.id = id;
        this.nombre = empleado;
        this.hijoiz = null;
        this.hijode = null;
        }
    }

    Nodo raiz;

    public ArbolBinario() {
        raiz = null;
    }

    public void insertar(int id, t empleado) {
        raiz = insertarRecursivo(raiz, id, empleado);
    }

    private Nodo insertarRecursivo(Nodo actual, int id, t empleado) {
        // Caso base: Si la posición actual es nula, creamos el nuevo nodo
        if (actual == null) {
            return new Nodo(id, empleado);
        }

        // Si el id es menor que el id actual, vamos a la izquierda
        if (id < actual.id) {
            actual.hijoiz = insertarRecursivo(actual.hijoiz, id, empleado);
        } 
        // Si el id es mayor que el id actual, vamos a la derecha
        else if (id > actual.id) {
            actual.hijode = insertarRecursivo(actual.hijode, id, empleado);
        }
                
        return actual;
    }
    
    public boolean buscar(int id) {
        return buscarRecursivo(raiz, id);
    }
    
    private boolean buscarRecursivo(Nodo actual, int id) {
        // Caso base 1: El nodo actual es null (no se encontró el id)
        if (actual == null) {
            return false;
        }

        // Caso base 2: El id es igual al id del nodo actual (se encontró)
        if (id == actual.id) {
            return true;
        }

        // Si el id es menor, buscamos en el subárbol hijoiz
        if (id < actual.id) {
            return buscarRecursivo(actual.hijoiz, id);
        } 
        // Si el id es mayor, buscamos en el subárbol hijode
        else { // id > actual.id
            return buscarRecursivo(actual.hijode, id);
        }
    }
    
    public Object getnombre(int id){
        return getnombreRecursivo(raiz, id);
    }
    
    private Object getnombreRecursivo(Nodo actual, int id){
        // Caso base 1: El nodo actual es null (no se encontró el id)
        if (actual == null) {
            return null;
        }

        // Caso base 2: El id es igual al id del nodo actual (se encontró)
        if (id == actual.id) {
            return actual.nombre;
        }

        // Si el id es menor, buscamos en el subárbol hijoiz
        if (id < actual.id) {
            return getnombreRecursivo(actual.hijoiz, id);
        } 
        // Si el id es mayor, buscamos en el subárbol hijode
        else { // id > actual.id
            return getnombreRecursivo(actual.hijode, id);
        }
    }
    
    public void eliminar(int id) {
        raiz = eliminarRecursivo(raiz, id);
    }
    
    private Nodo eliminarRecursivo(Nodo actual, int id) {
        if (actual == null) {
            return null; // El id no se encontró
        }

        // 1. Buscamos el nodo a eliminar
        if (id < actual.id) {
            actual.hijoiz = eliminarRecursivo(actual.hijoiz, id);
            return actual;
        } else if (id > actual.id) {
            actual.hijode = eliminarRecursivo(actual.hijode, id);
            return actual;
        } 
        
        // 2. CASOS DE ELIMINACIÓN (id == actual.id)
        
        // Caso 1: Nodo con 0 o 1 hijo
        if (actual.hijoiz == null) {
            return actual.hijode; // Si el hijoiz es null, retorna el hijode (puede ser null también)
        }
        if (actual.hijode == null) {
            return actual.hijoiz; // Si el hijode es null, retorna el hijoiz
        }
        
        // Caso 3: Nodo con 2 hijos
        // Encontramos el sucesor inorden (el nodo más pequeño en el subárbol hijode)
        int sucesorid = encontraridMasPequeno(actual.hijode);
        
        // Reemplazamos el id del nodo a eliminar por el del sucesor
        actual.id = sucesorid;
        
        // Eliminamos el sucesor inorden del subárbol hijode (ya que lo movimos)
        actual.hijode = eliminarRecursivo(actual.hijode, sucesorid);
        
        return actual;
    }
    
    private int encontraridMasPequeno(Nodo nodo) {
        return nodo.hijoiz == null ? nodo.id : encontraridMasPequeno(nodo.hijoiz);
    }
    
    public void recorrerInorden() {
        System.out.print("Recorrido Inorden: ");
        recorrerInordenRecursivo(raiz);
        System.out.println();
    }
    
    private void recorrerInordenRecursivo(Nodo nodo) {
        if (nodo != null) {
            recorrerInordenRecursivo(nodo.hijoiz); // Visita el subárbol izquierda
            System.out.print("" + nodo.id +" "+ nodo.nombre + " ");  // Visita la raíz
            recorrerInordenRecursivo(nodo.hijode);  // Visita el subárbol derecho
        }
    }
    
    public void recorrerPreorden() {
        System.out.print("Recorrido Preorden: ");
        recorrerPreordenRecursivo(raiz);
        System.out.println();
    }
    
    private void recorrerPreordenRecursivo(Nodo nodo) {
        if (nodo != null) {
            System.out.print("" + nodo.id +" "+ nodo.nombre + " ");     // 1. Visita la Raíz
            recorrerPreordenRecursivo(nodo.hijoiz); // 2. Visita el subárbol izquierdo
            recorrerPreordenRecursivo(nodo.hijode);  // 3. Visita el subárbol derecho
        }
    }
    
    public void recorrerPostorden() {
        System.out.print("Recorrido Postorden: ");
        recorrerPostordenRecursivo(raiz);
        System.out.println();
    }
    
    private void recorrerPostordenRecursivo(Nodo nodo) {
        if (nodo != null) {
            recorrerPostordenRecursivo(nodo.hijoiz); // 1. Visita el subárbol izquierdo
            recorrerPostordenRecursivo(nodo.hijode);  // 2. Visita el subárbol derecho
            System.out.print("" + nodo.id +" "+ nodo.nombre + " ");      // 3. Visita la Raíz
        }
    }
}
