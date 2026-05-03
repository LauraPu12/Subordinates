
package com.mycompany.subordinates;

import java.io.*; 
import java.util.*; 

public class Subordinates { 
    public static void main(String[] args) throws Exception {

        // BufferedReader para leer entrada rápido 
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
       
        int n = Integer.parseInt(br.readLine()); // Número de empleados (nodos del árbol)
        
        int[] parent = new int[n + 1]; // parent[i] = jefe directo del empleado i
        
        int[] childCount = new int[n + 1]; // childCount[i] = cantidad de hijos directos del nodo i
        
        int[] sub = new int[n + 1]; // sub[i] = número total de subordinados (resultado final)
        
        StringTokenizer st = new StringTokenizer(br.readLine()); // Leer la línea con los jefes (p2, p3, ..., pn)

        // Construcción de la relación padre-hijo
        for (int i = 2; i <= n; i++) {
            parent[i] = Integer.parseInt(st.nextToken()); // Leer el jefe del empleado i

            childCount[parent[i]]++; // Incrementar el número de hijos del jefe
        }
        // Cola para procesar nodos 
        Deque<Integer> queue = new ArrayDeque<>();
        // Inicializamos la cola con las hojas (nodos sin hijos)
        for (int i = 1; i <= n; i++) {
            if (childCount[i] == 0) {
                queue.add(i); // hoja listo para procesar
            }
        }
        //de hojas hacia la raíz
        while (!queue.isEmpty()) {
            int u = queue.poll(); // Sacar un nodo ya resuelto 
            int p = parent[u]; //obtener el padre
            
            if (p != 0) { // Si tiene padre (el nodo 1 no tiene)
                // Sumar al padre:

                sub[p] += 1 + sub[u]; // 1 (por el hijo u) + los subordinados de u
                // Reducir el conteo de hijos pendientes del padre
                childCount[p]--;
                // Si el padre ya recibió todos sus hijos esta listo
                if (childCount[p] == 0) {
                    queue.add(p);
                }
            }
        }
        //salida
        StringBuilder out = new StringBuilder();
        // Imprimir el número de subordinados de cada empleado
        for (int i = 1; i <= n; i++) {
            out.append(sub[i]).append(" ");
        }
        System.out.println(out);
    }
}
