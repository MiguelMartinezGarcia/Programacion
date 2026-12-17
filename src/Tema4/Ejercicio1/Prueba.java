package Tema4.Ejercicio1;

public class Prueba {
    static void main() {

        Incidencia i1 = new Incidencia("Tuberia rota");
        Incidencia i2 = new Incidencia("Fuego descontrolado");
        Incidencia i3 = new Incidencia("Fusible quemado");
        Incidencia i4 = new Incidencia("Suelo levantado");
        Incidencia i5 = new Incidencia("Armario roto");
        Incidencia i6 = new Incidencia("Cambio de aceite", Prioridad.ALTA);


        IO.println(i1);
        IO.println(i2);
        IO.println(i3);
        IO.println(i4);
        IO.println(i5);
        IO.println(i6);

        IO.println("El numero de incidencias abiertas es: " + Incidencia.getIncidenciasAbiertas());

        i1.cerrar();
        i3.cerrar();
        i5.cerrar();

        IO.println(i1);
        IO.println(i2);
        IO.println(i3);
        IO.println(i4);
        IO.println(i5);
        IO.println(i6);

        IO.println("El numero de incidencias abiertas aun es: " + Incidencia.getIncidenciasAbiertas());
    }
}
