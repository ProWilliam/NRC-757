# 📘 Proyecto: Ordenar y Buscar Empleados en Java

Este proyecto implementa un programa en **Java** que gestiona una lista de empleados, ordenándolos por salario y permitiendo realizar búsquedas lineales y binarias sobre dicha lista.

---

## 📂 Estructura del proyecto

```
Semana_5/
│
├── src/
│   └── OrdenarEmpleados.java
│
├── bin/   (se genera automáticamente al compilar)
│
└── README.md
```


- **`src/`** → Contiene el código fuente en Java.  
- **`bin/`** → Contendrá los archivos compilados `.class`.  
- **`README.md`** → Documentación del proyecto.  

---

## ⚙️ Requisitos previos

1. **Instalar JDK (Java Development Kit)**  
   - Se recomienda **JDK 17 o superior**, aunque el código funciona también en **Java 8**.  
   - Verifica la instalación con:  
     ```bash
     java -version
     javac -version
     ```

2. **Instalar VS Code**  
   - Descarga [Visual Studio Code](https://code.visualstudio.com/).  
   - Instala la extensión **Extension Pack for Java** desde el Marketplace.

---

## 🚀 Ejecución del programa

### 1. Compilar
Desde la terminal integrada de VS Code, estando en la carpeta raíz del proyecto:

Compila el codigo con el siguiente comando:
```bash
javac -d bin src/OrdenarEmpleados.java
```

2. Ejecutar
Ejecuta el programa con:

```bash
java -cp bin OrdenarEmpleados
```

# 📑 Descripción del código

## Clase `Empleado`
Representa un empleado con los siguientes atributos:
- **nombre**
- **apellido**
- **género**
- **salario**

La clase incluye un método `toString()` para mostrar la información del empleado en formato legible.

---

## Clase principal `OrdenarEmpleados`

### Funcionalidades principales:
1. **Creación de lista de empleados**  
   Se inicializa una lista (`ArrayList`) con varios objetos de tipo `Empleado`.

2. **Ordenamiento por salario**  
   Se utiliza `Collections.sort` junto con un `Comparator` para ordenar la lista de empleados en orden ascendente según el campo `salario`.

3. **Impresión de la lista ordenada**  
   Se recorre la lista y se imprime cada empleado en consola.

4. **Métodos de búsqueda implementados**  
   - **Búsqueda lineal**:  
     Recorre la lista elemento por elemento hasta encontrar el salario buscado.  
     ```java
     public static Empleado busquedaLineal(List<Empleado> empleados, double salario)
     ```
   - **Búsqueda binaria**:  
     Requiere que la lista esté previamente ordenada. Divide la lista en mitades sucesivas para encontrar el salario buscado de manera más eficiente.  
     ```java
     public static Empleado busquedaBinaria(List<Empleado> empleados, double salario)
     ```

---

## Flujo del programa
1. Se crea la lista de empleados con datos iniciales.  
2. Se ordena la lista por salario.  
3. Se imprime la lista ordenada en consola.  
4. Se realiza una búsqueda lineal y una búsqueda binaria para un salario específico (`2583729`).  
5. Se muestran los resultados de ambas búsquedas en consola.

---


