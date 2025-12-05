import { Injectable } from '@angular/core';
import { PaymentCallback } from '../dto/payment-callback';
import { HttpClient } from '@angular/common/http';
import { AppConstants } from '../../app.constants';

@Injectable({
  providedIn: 'root'
})
export class PaymentService {

  private RAZORPAY_KEY = 'rzp_test_HWPbMegfOzVBAc';

  constructor(private httpClient: HttpClient) { }

  processPayment(orderId: string, amount: number): void {
    const options: any = {
      key: this.RAZORPAY_KEY,
      amount: amount * 100,
      name: 'AK Mart',
      description: 'Ecommerce order',
      order_id: orderId,
      handler: (response: any) => {
        if (response && response.razorpay_payment_id) {
          const paymentPayload = {
            razorpayOrderId: orderId,
            razorpayPaymentId: response.razorpay_payment_id,
            razorpaySignature: response.razorpay_signature
          };
          console.log('response 1'+ JSON.stringify(response));
          console.log('payment call back   2 '+JSON.stringify(paymentPayload));

          this.paymentCallback(paymentPayload);
        }
      },
      prefill: {
        name: 'AK Mart',
        email: 'akputtapaga@gmail.com',
        contact: 8143040540
      },
      notes: {
        address: 'Customer Address'
      },
      theme: {
        'color': '#3399cc'
      }
    };

    const rzp1 = new Razorpay(options);
    rzp1.open();

  }

  paymentCallback(paymentCallBack: PaymentCallback):void {
    console.log('backend api call for payment call back');
    this.httpClient.put<PaymentCallback>(AppConstants.ORDER_ENDPOINT, paymentCallBack).subscribe({
      next:(response) => console.log("Payment callback success: ", response),
      error: (error) => console.log("Payment callback failed: ", error)
    });
  }

}
