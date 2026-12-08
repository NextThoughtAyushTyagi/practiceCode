package com.practice.patterns.Adaptor;

public class PaymentGatewayAdapter implements PaymentService {


    public ExternalPaymentGateway externalPaymentGateway;

    public PaymentGatewayAdapter() {
    }

    public PaymentGatewayAdapter(ExternalPaymentGateway externalPaymentGateway) {
        this.externalPaymentGateway = externalPaymentGateway;
    }

    @Override
    public void pay(Double amount) {
     externalPaymentGateway.makePayment(amount);
    }
}
