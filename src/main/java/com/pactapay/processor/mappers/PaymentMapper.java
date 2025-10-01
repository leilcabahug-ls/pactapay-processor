package com.pactapay.processor.mappers;

import com.adyen.model.checkout.CardDetails;
import com.adyen.model.checkout.CheckoutPaymentMethod;
import com.adyen.model.checkout.PaymentRequest;
import com.adyen.model.checkout.PaymentResponse;
import com.pactapay.processor.models.payments.PaymentReq;
import com.pactapay.processor.models.payments.PaymentRes;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PaymentMapper {

  @Mapping(target = "paymentMethod", ignore = true)
  PaymentRequest toPaymentRequest(PaymentReq paymentReq);

  PaymentRes toPaymentResponse(PaymentResponse paymentResponse);

  @AfterMapping
  default void toPaymentRequest(@MappingTarget PaymentRequest paymentRequest, PaymentReq paymentReq) {
    paymentRequest.setMerchantAccount("CampLegalECOM");

    var paymentMethod = paymentReq.getPaymentMethod();
    if (paymentMethod == null || paymentMethod.getEncryptedCard() == null) {
      return;
    }

    CardDetails cardDetails = new CardDetails()
        .encryptedCard(paymentMethod.getEncryptedCard())
        .type(CardDetails.TypeEnum.SCHEME);

    paymentRequest.setPaymentMethod(new CheckoutPaymentMethod(cardDetails));
  }
}
