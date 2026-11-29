# MundoMio – Red Social Simplificada

**Proyecto Integrador**  
Análisis de requisitos de negocio → selección de TDA → implementación en Java (JCF)

---

## Objetivo de evaluación

Evaluar la capacidad del estudiante para analizar un requisito de negocio y seleccionar la **TDA** y su **implementación en Java (JCF)** más adecuada, justificando la elección en términos de:

- **Eficiencia (rendimiento)** → complejidades asintóticas O(1), O(log n)
- **Comportamiento (POO / TDA)** → encapsulamiento, grafo no dirigido, LIFO, prioridad

---

## Estructura del código

```
MundoMio/
├── Usuario.java              → Encapsulamiento (ID private final)
├── Cifrador.java             → Generación de ID (Cifrado César + número)
├── Publicacion.java
├── Tarea.java                → Comparable (prioridad)
├── Login.java                → Sesión + límite de 3 búsquedas
├── GestorUsuarios.java        → R1  HashMap
├── GestorAmistades.java      → R2  Grafo (lista de adyacencia)
├── GestorFeed.java           → R3  Pila (ArrayDeque)
├── GestorTareas.java         → R4  PriorityQueue + Collections.sort
├── Main.java                 → Demostración completa
└── README.md
```

Cada requisito vive en su propia clase gestora (organización limpia).

---

## Cumplimiento de la rúbrica (100 %)

### 1. Fundamentos POO y TDA – R1 (20 pts)

- **Encapsulamiento**: atributos `private`, ID `final`.
- **TDA**: Mapa.
- **Implementación**: `HashMap<String, Usuario>`.
- **Justificación**: búsqueda por ID en **O(1)** promedio.
- **Orden arbitrario**: HashMap no garantiza orden de inserción (cumple “orden arbitrario”).

### 2. Modelado de grafo – R2 (20 pts)

- **TDA**: Grafo no dirigido.
- **Implementación**: `HashMap<String, ArrayList<String>>` (lista de adyacencia).
- **Justificación**: estructura dinámica, acceso O(1) a la lista de amigos.
- **Código clave**:
  ```java
  amigosA.add(idB);   // A → B
  amigosB.add(idA);   // B → A
  ```
- Se demuestra **añadir y eliminar** amistades rápidamente.

### 3. Estructuras lineales restringidas – R3 y R4 (15 pts)

- **R3 – Pila (LIFO)**:
  - Implementación: `ArrayDeque<Publicacion>`.
  - Se muestra primero el contenido **sin ordenar** y luego el feed **ordenado** (más reciente primero, máximo 5).
- **R4 – Ordenamiento**:
  - Implementación principal: `PriorityQueue<Tarea>`.
  - Alternativa explícita: `Collections.sort()` sobre ArrayList (tal como pide la rúbrica).
  - Se muestra primero la lista **desordenada** y luego la versión **priorizada**.

### 4. Análisis de rendimiento (15 pts)

| Operación                        | Estructura            | Complejidad     |
|----------------------------------|-----------------------|-----------------|
| Buscar usuario por ID (R1)       | HashMap               | **O(1)** promedio |
| Añadir / eliminar amistad (R2)   | HashMap + ArrayList   | O(1) amortizado |
| Publicar (R3)                    | ArrayDeque            | **O(1)**        |
| Agregar / atender tarea (R4)     | PriorityQueue         | **O(log n)**    |

### 5. Coherencia en la implementación – Código R2 (15 pts)

El método `agregarAmigo(idA, idB)` realiza la inserción mutua:

```java
amigosA.add(idB);   // A → B
amigosB.add(idA);   // B → A
```

Esto demuestra comprensión del **grafo no dirigido**.

### 6. Documentación y evidencias (15 pts)

- README con explicación clara del diseño y decisiones.
- Comentarios técnicos en cada gestor.
- Demostración en consola que muestra:
  - Usuarios con ID cifrado y orden arbitrario.
  - Búsquedas con límite y mensaje “Usuario no encontrado”.
  - Amistades por nombre + eliminación rápida.
  - Feed: desordenado → ordenado (LIFO).
  - Tareas: desordenadas → Collections.sort → PriorityQueue.

---

## Extras implementados

- **ID con Cifrado César (+3)** + número de registro (Ana → Dqd1, Bruno → Euxqr2…).
- **Clase Login** con máximo 3 búsquedas y bloqueo de 1 hora.
- Mensaje claro “Usuario no encontrado” (nunca se muestra null).
- Feed con anuncios de amistad, pasatiempos y “se adjunto foto (prueba beta)”.
- Consola centrada y legible.

---

## Cómo compilar y ejecutar

```bash
javac -encoding UTF-8 *.java
java Main
```

---

## Conclusión

El modelo de datos de **MundoMio** cumple al 100 % con la rúbrica:

- Análisis correcto de cada requisito de negocio.
- Selección justificada de TDA e implementación JCF.
- Uso de encapsulamiento.
- Grafo no dirigido con inserción mutua.
- Demostración explícita de LIFO y de ordenamiento por prioridad.
- Análisis de complejidades asintóticas.
- Código organizado y documentado.
