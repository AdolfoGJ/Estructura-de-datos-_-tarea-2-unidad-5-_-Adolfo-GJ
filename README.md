# Métodos de ordenamiento: QuickSort y ShellSort

Proyecto de la Unidad 5 de Estructura de Datos. Contiene dos implementaciones en Java que ordenan arreglos de enteros de menor a mayor.

## Estructura

```text
Tarea2Unidad5/
├── README.md
└── src/
    └── Metodos_de_ordenamiento/
        ├── QuickSort.java
        ├── ShellSort.java
        └── PruebaOrdenamiento.java
```

## Requisitos
- JDK instalado (Java 8 o superior).
- Terminal o consola.

## Clonar el repositorio
Sustituye `USUARIO` y `REPOSITORIO` por los datos de tu repositorio:

```bash
git clone https://github.com/USUARIO/REPOSITORIO.git
cd REPOSITORIO
```

## Compilar
Desde la carpeta raíz del proyecto:

```bash
javac -d out src/Metodos_de_ordenamiento/*.java
```

## Ejecutar

```bash
java -cp out Metodos_de_ordenamiento.PruebaOrdenamiento
```

## Salida esperada

```text
Arreglo original:
[34, 8, 64, 51, 32, 21, 5, 13, 8]

Resultado con QuickSort:
[5, 8, 8, 13, 21, 32, 34, 51, 64]

Resultado con ShellSort:
[5, 8, 8, 13, 21, 32, 34, 51, 64]
```

La salida anterior es la salida esperada al ejecutar el programa; toma una captura de tu propia consola para incluir evidencia real en el reporte.
