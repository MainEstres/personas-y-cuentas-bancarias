package clases;

import java.util.ArrayList;
import java.util.Random;

public class CuentaBancaria extends Persona {
    // Atributos
    private double saldo;
    private Persona titular;
    private int numeroCuenta;
    private static ArrayList<CuentaBancaria> listaDeCuentaBancaria = new ArrayList<>();
    public static ArrayList<Integer> numerosCuentas = new ArrayList<>();

    // Constructor
    public CuentaBancaria(Persona titular, double saldo) {
        super(titular.getNombre(), titular.getEdad());
        this.titular = titular;
        this.saldo = saldo;
        this.numeroCuenta = generadorNumeroCuenta();

        listaDeCuentaBancaria.add(this);
    }

    // Getters y Setters
    public Persona getTitular() {
        return titular;
    }

    public void setTitular(Persona titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public int getNumeroCuenta() {
        return numeroCuenta;
    }

    public ArrayList<CuentaBancaria> getListaDeCuentaBancaria() {
        return listaDeCuentaBancaria;
    }

    // Generador random de numeroCuenta
    private int generadorNumeroCuenta() {
        Random random = new Random();
        int nroRandom = 100000 + random.nextInt(900000); /* 1000 ... 9999 */
        if (numerosCuentas.contains(nroRandom)) {
            return this.generadorNumeroCuenta();
        }
        return nroRandom;
    }

    public double depositar(double monto) {
        saldo += monto;
        System.out.println("Deposito exitoso. Tu saldo es de: " + saldo);
        return saldo;
    }

    public double retirar(double monto) {
        if (saldo < monto || saldo < 0) {
            System.out.println("Saldo Insuficiente. Tu saldo es: " + saldo);
            return saldo;
        }
        saldo -= monto;
        System.out.println("Retiro con exito. Tu saldo es: " + saldo);
        return saldo;

    }

    public static void desplegarInformacionTodasCuentas() {
        if (listaDeCuentaBancaria.isEmpty()) {
            System.out.println("No hay cuenta resgistrada");
        } else {
            for (CuentaBancaria cuenta : listaDeCuentaBancaria) {
                cuenta.desplegarInformacion();
            }
        }
    }

    public void desplegarInformacion() {
        System.out.println("Titular: " + titular + ", Saldo: " + saldo + ", Numero de Cuenta: " + numeroCuenta);
    }
}
