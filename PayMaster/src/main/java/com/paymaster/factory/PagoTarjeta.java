package com.paymaster.factory;

public class PagoTarjeta implements MetodoPago{

@Override
public void realizarPago(double monto) {
    System.out.println("Procesando pago con tarjeta por: $" + monto);
}
}
