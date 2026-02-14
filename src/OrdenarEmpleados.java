// Esta línea importa herramientas ya hechas de Java.
// "java.util" contiene utilidades como listas y colecciones que usaremos más adelante.
import java.util.*;

// Aquí definimos una "clase" llamada Empleado.
// Una clase es como un molde o plantilla para crear objetos (personas en este caso).
class Empleado {
    // Estos son los "atributos" o características que tendrá cada empleado.
    String nombre;
    String apellido;
    String genero;
    double salario; // "double" significa que puede guardar números con decimales.

    // Este es el "constructor". Sirve para crear un empleado nuevo con sus datos.
    public Empleado(String nombre, String apellido, String genero, double salario) {
        this.nombre = nombre;   // Guardamos el nombre que nos den.
        this.apellido = apellido; // Guardamos el apellido.
        this.genero = genero;   // Guardamos el género (M o F).
        this.salario = salario; // Guardamos el salario.
    }

    // Este método sirve para mostrar la información del empleado como texto.
    // Cuando imprimimos un empleado, aparecerá en este formato.
    @Override
    public String toString() {
        return nombre + " " + apellido + " | Género: " + genero + " | Salario: " + salario;
    }
}

// Aquí empieza la clase principal que contiene el programa.
// "public class OrdenarEmpleados" es el nombre del programa.
public class OrdenarEmpleados {

    // Este método hace una "búsqueda lineal".
    // Significa que revisa uno por uno los empleados hasta encontrar el salario buscado.
    public static Empleado busquedaLineal(List<Empleado> empleados, double salario) {
        for (Empleado e : empleados) { // Recorremos la lista de empleados.
            if (e.salario == salario) { // Si el salario coincide con el que buscamos...
                return e; // ...devolvemos ese empleado.
            }
        }
        return null; // Si no lo encuentra, devuelve "null" (nada).
    }

    // Este método hace una "búsqueda binaria".
    // Es más rápida que la lineal, pero necesita que la lista esté ordenada primero.
    public static Empleado busquedaBinaria(List<Empleado> empleados, double salario) {
        int inicio = 0, fin = empleados.size() - 1; // Definimos el rango de búsqueda.
        while (inicio <= fin) { // Mientras el rango sea válido...
            int medio = (inicio + fin) / 2; // Calculamos el punto medio.
            Empleado e = empleados.get(medio); // Tomamos el empleado en esa posición.
            if (e.salario == salario) { // Si el salario coincide...
                return e; // Lo devolvemos.
            } else if (e.salario < salario) { // Si el salario es menor...
                inicio = medio + 1; // Buscamos en la parte derecha.
            } else { // Si el salario es mayor...
                fin = medio - 1; // Buscamos en la parte izquierda.
            }
        }
        return null; // Si no lo encuentra, devuelve "null".
    }

    // Este es el "método principal". Aquí empieza a ejecutarse el programa.
    public static void main(String[] args) {
        // Creamos una lista vacía de empleados.
        List<Empleado> empleados = new ArrayList<>();

        // Agregamos empleados a la lista con sus datos.
        empleados.add(new Empleado("Carlos Alberto", "Martínez Rodríguez", "M", 1961114));
        empleados.add(new Empleado("Teresa", "Nicolás Otaño", "F", 2952670));
        empleados.add(new Empleado("Rosa Alquidia", "Lázala Polanco", "F", 2338617));
        empleados.add(new Empleado("Ivellisse", "Estévez Ventura", "M", 2355228));
        empleados.add(new Empleado("Margarita", "Núñez de la Cruz", "F", 1801728));
        empleados.add(new Empleado("Belkis Josefina", "Hernández", "F", 3124269));
        empleados.add(new Empleado("Ruth", "Ortega", "F", 2975450));
        empleados.add(new Empleado("Lourdes", "Florentino de la Cruz", "F", 2306902));
        empleados.add(new Empleado("Luisa", "Mejía", "F", 2583729));
        empleados.add(new Empleado("Cándido Mercedes", "Vargas", "M", 2160378));

        // Ordenamos la lista por salario de menor a mayor.
        Collections.sort(empleados, Comparator.comparingDouble(e -> e.salario));

        // Mostramos la lista ordenada en pantalla.
        System.out.println("Lista ordenada por salario:");
        for (Empleado e : empleados) {
            System.out.println(e); // Aquí se usa el método toString para mostrar cada empleado.
        }

        // Ejemplo de búsqueda lineal:
        double salarioBuscado = 2583729; // Este es el salario que queremos encontrar.
        Empleado resultadoLineal = busquedaLineal(empleados, salarioBuscado);
        System.out.println("\nResultado búsqueda lineal:");
        System.out.println(resultadoLineal != null ? resultadoLineal : "No encontrado");

        // Ejemplo de búsqueda binaria:
        Empleado resultadoBinaria = busquedaBinaria(empleados, salarioBuscado);
        System.out.println("\nResultado búsqueda binaria:");
        System.out.println(resultadoBinaria != null ? resultadoBinaria : "No encontrado");
    }
}
