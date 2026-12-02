package com.lastma.services;

import com.lastma.dtos.requests.PaymentRequestDto;
import com.lastma.dtos.requests.UpdatePaymentRequestDto;
import com.lastma.dtos.response.PaymentResponseDto;
import com.lastma.dtos.response.UpdatePaymentResponseDto;

public interface PaymentService {
    PaymentResponseDto makePayment(PaymentRequestDto request);

    UpdatePaymentResponseDto updatePayment(UpdatePaymentRequestDto request, String id);

    PaymentResponseDto viewPayment(String id);
}
