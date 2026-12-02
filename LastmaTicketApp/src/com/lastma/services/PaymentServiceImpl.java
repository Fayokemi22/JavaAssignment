
package com.lastma.services;

import com.lastma.data.models.Payment;
import com.lastma.data.repositories.PaymentRepository;
import com.lastma.dtos.requests.PaymentRequestDto;
import com.lastma.dtos.requests.UpdatePaymentRequestDto;
import com.lastma.dtos.response.PaymentResponseDto;
import com.lastma.dtos.response.UpdatePaymentResponseDto;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository repository;

    @Override
    public PaymentResponseDto makePayment(PaymentRequestDto request) {
        Payment payment = new Payment();

        payment.setPaymentReference(request.getPaymentReference());
        payment.setAmount(request.getAmount());
        payment.setPaymentDate(LocalDateTime.now());

        repository.save(payment);

        PaymentResponseDto response = new PaymentResponseDto();
        response.setId(payment.getId());
        response.setPaymentReference(payment.getPaymentReference());
        response.setAmount(payment.getAmount());
        response.setPaymentDate(payment.getPaymentDate());

        return response;
    }

    @Override
    public UpdatePaymentResponseDto updatePayment(UpdatePaymentRequestDto request, String id) {
        Payment payment = repository.findById(id).orElse(null);

        if (payment == null) {
            return null;
        }

        payment.setPaymentReference(request.getPaymentReference());
        payment.setAmount(request.getAmount());
        payment.setPaymentDate(request.getPaymentDate());

        repository.save(payment);

        UpdatePaymentResponseDto response = new UpdatePaymentResponseDto();
        response.setId(payment.getId());
        response.setPaymentReference(payment.getPaymentReference());
        response.setAmount(payment.getAmount());
        response.setPaymentDate(payment.getPaymentDate());

        return response;
    }

    @Override
    public PaymentResponseDto viewPayment(String id) {
        Payment payment = repository.findById(id).orElse(null);

        if (payment == null) {
            return null;
        }

        PaymentResponseDto response = new PaymentResponseDto();
        response.setId(payment.getId());
        response.setPaymentReference(payment.getPaymentReference());
        response.setAmount(payment.getAmount());
        response.setPaymentDate(payment.getPaymentDate());

        return response;
    }
}
