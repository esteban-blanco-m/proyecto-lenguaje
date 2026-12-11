# Proyecto Lenguaje

**Milenguaje: intérprete de un lenguaje de programación en español con ANTLR4**

Lenguaje propio con sintaxis parecida a C/Java pero con palabras clave en español. La gramática está definida en ANTLR4 y los programas se ejecutan recorriendo el árbol sintáctico con un *visitor* en Java.

## Cómo funciona

```mermaid
flowchart LR
    A[Programa .ml] --> B[MilenguajeLexer]
    B -->|tokens| C[MilenguajeParser]
    C -->|árbol sintáctico| D[EvalVisitor]
    D --> E[Salida en consola]
    C -.->|errores| F[SyntaxErrorListener]
```

| Archivo | Rol |
|---------|-----|
| `src/Milenguaje.g4` | Gramática (léxico y sintaxis) |
| `src/MilenguajeLexer.java`, `MilenguajeParser.java`, `*Visitor.java`, `*Listener.java` | Generados por ANTLR a partir de la gramática |
| `src/EvalVisitor.java` | Intérprete: tabla de variables, funciones, evaluación de expresiones y control de flujo |
| `src/SyntaxErrorListener.java` | Reporta errores sintácticos con línea y columna |
| `src/Main.java` | Punto de entrada |

## Precedencia de operadores

```mermaid
flowchart TB
    O["o"] --> Y["y"] --> EQ["== !="] --> REL["< <= > >="] --> ADD["+ -"] --> MUL["* / %"] --> POW["^ (asociativo a la derecha)"] --> UN["no, + y - unarios"] --> P["literal · variable · llamada · ( expr )"]
```

De arriba (menor precedencia) hacia abajo (mayor precedencia).

## Características

- Tipos: `entero`, `decimal`, `booleano`, `cadena`.
- Entrada y salida: `imprimir(expr)` y `escanear(variable)`.
- Control de flujo: `si / sino`, `mientras`, `para`.
- Funciones con parámetros y `retornar`.
- Operadores aritméticos, relacionales y lógicos (`y`, `o`, `no`).
- Comentarios `//` y `/* */`.
- Identificadores de máximo 10 caracteres.

Limitaciones: no hay arreglos ni objetos, las cadenas son de una sola línea y los errores de tipo se detectan en ejecución.

## Ejemplo

```text
decimal pi;
decimal radio;
decimal area;

pi = 3.141592653589793;
escanear(radio);

si (radio > 0.0) {
    area = pi * radio * radio;
    imprimir("El área es: ");
    imprimir(area);
} sino {
    imprimir("Error: el radio debe ser mayor a 0.");
}
```

Más ejemplos en [`ejemplos/`](ejemplos): área de un círculo y los primeros números de Fibonacci.

## Ejecución

Requiere Java 17+ y [ANTLR 4.13.2](https://www.antlr.org/download.html) (`antlr-4.13.2-complete.jar`).

```bash
cd src
javac -cp ".:antlr-4.13.2-complete.jar" *.java
java  -cp ".:antlr-4.13.2-complete.jar" Main ../ejemplos/fibonacci.ml
```

En Windows usa `;` en lugar de `:` en el classpath.

Para regenerar el lexer y el parser después de cambiar la gramática:

```bash
java -jar antlr-4.13.2-complete.jar -visitor Milenguaje.g4
```

La documentación completa del lenguaje y las evidencias de ejecución están en [`docs/documentacion-lenguaje.pdf`](docs/documentacion-lenguaje.pdf).

---

Taller 1: Aplicación de lenguajes regulares y libres de contexto, Pontificia Universidad Javeriana.
**Integrantes:** Daniel Felipe Ramírez Vargas · Guillermo Andrés Aponte Cárdenas · Esteban Blanco Madrid
