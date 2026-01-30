package com.paymaster.factory;

public class PagoEfectivo implements MetodoPago {
    @Override
    public void realizarPago(double monto) {
        System.out.println("Procesando pago en efectivo por: $" + monto);
    }

}
