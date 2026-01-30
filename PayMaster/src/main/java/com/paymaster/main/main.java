package com.paymaster.main;

import com.paymaster.repository.*;
import com.paymaster.service.PaymentService;

public class main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        IPaymentRepository repository = new CloudPaymentRepository();

        PaymentService service = new PaymentService(repository);

        System.out.println("--- Iniciando Transacción 1 ---");
        service.checkout(100.50, "TARJETA");

        System.out.println("\n--- Iniciando Transacción 2 ---");
        service.checkout(45.00, "EFECTIVO");
    }
}
