import clases.CuentaBancaria;
import clases.Persona;

public class Aplicacion {

    public static void main(String[] args) {

        Persona p1 = new Persona("Nicolas", 18);
        Persona p2 = new Persona("Raul", 25);
        Persona p3 = new Persona("Camila", 21);
        CuentaBancaria c1 = new CuentaBancaria(p1, 8000);
        CuentaBancaria c2 = new CuentaBancaria(p2, 4000);
        CuentaBancaria c3 = new CuentaBancaria(p3, 10000);

        p1.desplegarInformacion();
        p2.desplegarInformacion();
        p3.desplegarInformacion();
        System.out.println("------------------------------");
        c1.desplegarInformacion();
        c2.desplegarInformacion();
        c3.desplegarInformacion();
        System.out.println("------------------------------");
        c1.retirar(4000);
        c2.depositar(8000);
        c1.desplegarInformacion();
        c2.desplegarInformacion();
        System.out.println("------------------------------");
        CuentaBancaria.desplegarInformacionTodasCuentas();
    }
}
