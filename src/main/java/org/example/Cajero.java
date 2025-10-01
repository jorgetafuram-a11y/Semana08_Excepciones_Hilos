package org.example;

public class Cajero implements Runnable {
    private final CuentaBancaria cuenta;
    private final double monto;

    public Cajero(CuentaBancaria cuenta, double monto) {
        this.cuenta = cuenta;
        this.monto = monto;
    }

    @Override
    public void run() {
        try {
            System.out.println(Thread.currentThread().getName() + " intenta retirar " + monto);
            cuenta.retirar(monto);
        } catch (SaldoInsuficienteException e) {
            System.out.println(Thread.currentThread().getName() + ": " + e.getMessage());
        }
    }
}

