# proyecto-G01TrazaCacao1
Proyecto integrador G01 TrazaCacao – Sistema de gestión y alertas para el proceso de cacao22
unversidad agraria del ecuaodr
FACULTAD DE CIENCIAS AGRARIAS 
CARRERA DE COMPUTACIÓN EN LÍNEA 

TALLER GRUPAL – SEMANA 7 
JAVA COLLECTIONS FRAMEWORK 

G01 – TRAZACACAO 

 

Asignatura 

Programación 3 (Orientada a Objetos Avanzada) 

Código 

120323UP34 

Curso 

Cuarto semestre – Paralelo ______ 

Período 

2026 – 2027 CII 

Docente 

Ing. Hamilton Francisco Villamar Barros, MSc. 

Integrantes 

Yessenia Nathaly Gallo Cevallos 
Geovanny Martín Castro Vargas 
Johan Maximiliano Pineda Rosales 
Alex Alfredo Alvarado Martínez 
Joseph Sampedro Zambrano 

Fecha 

____________________________ 

 

Guía de trabajo editable. Completar los espacios indicados, insertar las capturas reales de IntelliJ y añadir el enlace del repositorio o pull request. 

 

1. Objetivo del taller 

Incorporar al proyecto del grupo una clase Inventario que registre, depure, totalice, ordene y despache productos del tema TrazaCacao, utilizando List, Set, Map, Comparator y Deque, y demostrar su funcionamiento mediante una ejecución por consola. 

2. Integrantes y responsabilidades 

Integrante 

Responsabilidad 

Estado / observaciones 

Yessenia Nathaly Gallo Cevallos 

Coordinación, DemoTaller7.java, revisión e integración del PDF 

Pendiente / __________________ 

Geovanny Martín Castro Vargas 

ItemInventario.java y validación de datos 

Pendiente / __________________ 

Johan Maximiliano Pineda Rosales 

Inventario.java: List y Set 

Pendiente / __________________ 

Alex Alfredo Alvarado Martínez 

Inventario.java: Map, Comparator y Deque 

Pendiente / __________________ 

Joseph Sampedro Zambrano 

Pruebas, verificación, capturas y GitHub 

Pendiente / __________________ 

3. Productos utilizados – G01 TrazaCacao 

El grupo utiliza los tres tipos de producto establecidos en la guía del taller: 

CacaoEnGrano 

LoteFermentacion 

InsumoAgricola 

La cola de despacho (Deque) representa los sacos que salen hacia la exportadora. 

4. Datos de prueba del inventario 

Código 

Tipo 

Descripción 

Cantidad 

CAC-0001 

CacaoEnGrano 

Nacional seco 

450.0 

FER-0001 

LoteFermentacion 

Cajón 1 

320.0 

INS-0001 

InsumoAgricola 

Sacos de yute 

80.0 

CAC-0002 

CacaoEnGrano 

CCN-51 seco 

610.0 

CAC-0001 

CacaoEnGrano 

Nacional (reingreso) 

50.0 

5. Mi responsabilidad: DemoTaller7.java 

Crear el archivo DemoTaller7.java dentro del paquete servicio. El nombre del paquete debe coincidir con el de ItemInventario.java e Inventario.java. 

package ec.edu.uagraria.trazacacao.servicio; 
 
public class DemoTaller7 { 
    public static void main(String[] args) { 
        Inventario inv = new Inventario(); 
 
        inv.registrar(new ItemInventario( 
                "CAC-0001", "CacaoEnGrano", "Nacional seco", 450.0)); 
        inv.registrar(new ItemInventario( 
                "FER-0001", "LoteFermentacion", "Cajon 1", 320.0)); 
        inv.registrar(new ItemInventario( 
                "INS-0001", "InsumoAgricola", "Sacos de yute", 80.0)); 
        inv.registrar(new ItemInventario( 
                "CAC-0002", "CacaoEnGrano", "CCN-51 seco", 610.0)); 
        inv.registrar(new ItemInventario( 
                "CAC-0001", "CacaoEnGrano", "Nacional (reingreso)", 50.0)); 
 
        System.out.println("Registros (List): " + inv.registros().size()); 
        System.out.println("Codigos unicos (Set): " + inv.codigosUnicos()); 
        System.out.println("Total por tipo (Map): " + inv.totalPorTipo()); 
 
        System.out.println("Ordenados por cantidad (Comparator):"); 
        inv.ordenadosPorCantidad().forEach(i -> 
                System.out.printf(" %-9s %-17s %7.1f%n", 
                        i.codigo(), i.tipo(), i.cantidad())); 
 
        inv.ordenadosPorCantidad().forEach(inv::encolarDespacho); 
        System.out.println("Despacho (Deque): " 
                + inv.despacharSiguiente().orElseThrow().codigo() 
                + " | pendientes: " + inv.pendientesDespacho()); 
    } 
} 

Nota: este archivo depende de que tus compañeros hayan terminado las clases ItemInventario e Inventario. Si el paquete del proyecto es diferente, reemplazar la línea package por el paquete real. 

6. Evidencias de IntelliJ IDEA 

Insertar las capturas reales. No colocar imágenes simuladas. 

Captura 1. Árbol del proyecto donde se vea el paquete servicio y las tres clases. 

 

 

Captura 2. Código completo de DemoTaller7.java abierto en IntelliJ. 

 

 

 

 

Captura 3. Ejecución de DemoTaller7 en la consola, con los resultados visibles. 

 

 

 

7. Resultados de la ejecución 

Completar esta sección después de ejecutar el programa. Los resultados esperados, según el ejemplo de la guía del docente, son: 

Registros (List): 5 
Codigos unicos (Set): [CAC-0001, CAC-0002, FER-0001, INS-0001] 
Total por tipo (Map): {CacaoEnGrano=1110.0, InsumoAgricola=80.0, LoteFermentacion=320.0} 
Ordenados por cantidad (Comparator): 
CAC-0002 CacaoEnGrano       610.0 
CAC-0001 CacaoEnGrano       450.0 
FER-0001 LoteFermentacion   320.0 
INS-0001 InsumoAgricola      80.0 
CAC-0001 CacaoEnGrano        50.0 
Despacho (Deque): CAC-0002 | pendientes: 4 

Resultado real obtenido por el grupo: 

Después de ejecutar el programa, se obtuvieron los siguientes resultados: 

Registros (List): 5 

Códigos únicos (Set): [CAC-0001, CAC-0002, FER-0001, INS-0001] 

Total por tipo (Map): {CacaoEnGrano=1110.0, InsumoAgricola=80.0, LoteFermentacion=320.0} 

Ordenados por cantidad (Comparator): 

CAC-0002  CacaoEnGrano       610.0 
CAC-0001  CacaoEnGrano       450.0 
FER-0001  LoteFermentacion  320.0 
INS-0001  InsumoAgricola     80.0 
CAC-0001  CacaoEnGrano        50.0 

Despacho (Deque): CAC-0002 | pendientes: 4 

Conclusión: La ejecución permite comprobar el funcionamiento de las estructuras de datos List, Set, Map y Deque, así como el ordenamiento mediante Comparator. Los resultados muestran que los registros se almacenan, clasifican, agrupan y despachan correctamente. 

 

8. Verificación manual de un total 

Tipo seleccionado: CacaoEnGrano 

450.0 + 610.0 + 50.0 = 1,110.0 

Comparación con el programa: El resultado manual [coincide / no coincide] con el total mostrado por Map. 

Observaciones: Tipo seleccionado: CacaoEnGrano 

Cálculo manual: 

450.0 + 610.0 + 50.0 = 1,110.0 

Comparación con el programa: El resultado manual coincide con el total mostrado por Map. 

Observaciones: Se verificó manualmente la suma de los tres registros de CacaoEnGrano. El resultado obtenido fue 1,110.0, coincidiendo con el valor presentado por el programa. Esto demuestra que la operación de acumulación de cantidades funciona correctamente. 

 

9. Tabla de colecciones utilizadas 

Colección 

Método / uso 

¿Por qué se eligió? 

ArrayList (List) 

registrar() 

Guarda los registros en orden de llegada y admite repetidos. 

TreeSet (Set) 

codigosUnicos() 

Elimina códigos duplicados y los mantiene ordenados. 

TreeMap (Map) 

totalPorTipo() 

Acumula las cantidades por tipo y ordena las claves. 

Comparator 

ordenadosPorCantidad() 

Ordena de mayor a menor cantidad y desempata por código. 

ArrayDeque (Deque) 

encolarDespacho() / despacharSiguiente() 

Representa una cola FIFO de despacho. 

List.copyOf 

registros() 

Devuelve una copia inmutable de los registros. 

10. Enlace de GitHub 

Enlace al commit o pull request: __________________________________________ 

Rama de trabajo sugerida: taller07-colecciones 

Commit sugerido: Taller 7: Inventario con List, Set, Map, Comparator y Deque 

11. Declaración de uso de herramientas de IA 

Indicar si el grupo utilizó herramientas de IA como apoyo para comprender errores o revisar el trabajo: 11. Declaración de uso de herramientas de IA 

El grupo utilizó herramientas de Inteligencia Artificial (IA), como ChatGPT, únicamente como apoyo para comprender conceptos, resolver dudas, identificar posibles errores y revisar la estructura del trabajo. 

El código fue revisado por los integrantes del grupo, quienes deben comprender y explicar el funcionamiento de las colecciones List, Set, Map y Deque, así como el ordenamiento mediante Comparator. 

Todos los integrantes asumen la responsabilidad del trabajo presentado y de los resultados obtenidos. 

 

Todos los integrantes deben poder explicar las colecciones utilizadas y el funcionamiento del código. 

 
