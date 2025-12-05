import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, FormsModule, ReactiveFormsModule } from '@angular/forms';
import { CartService } from '../../services/cart.service';
import { Orderitems } from '../../dto/orderitems';
import { Order } from '../../dto/order';
import { Purchaseorder } from '../../dto/purchaseorder';
import { CheckoutService } from '../../services/checkout.service';
import { PaymentService } from '../../services/payment.service';
import { PaymentCallback } from '../../dto/payment-callback';
import { Router } from '@angular/router';

@Component({
  selector: 'app-checkout',
  imports: [ReactiveFormsModule],
  templateUrl: './checkout.component.html',
  styleUrl: './checkout.component.css'
})
export class CheckoutComponent implements OnInit{
  checkoutFormGroup!: FormGroup;

  totalPrice:number= 0;
  totalQuantity:number = 0;
  razorpayOrderId:string = "";

  constructor(private formBuilder:FormBuilder, private cartService:CartService,
              private checkoutService:CheckoutService, private paymentService:PaymentService,
              private router : Router){}

  ngOnInit(): void {

    this.reviewCartDetails();
    
    this.checkoutFormGroup =  this.formBuilder.group({
      customer:this.formBuilder.group({
        name:[''],
        email:[''],
        phoneNo:['']

      }),
      address: this.formBuilder.group({
        houseNo:[''],
        street:[''],
        city:[''],
        state:[''],
        zipCode:['']
      })
    })   
  }

  get getName(){ 
    return this.checkoutFormGroup.get('customer.name')}
  get email(){ 
    return this.checkoutFormGroup.get('customer.email')}
  get phoneNo(){ 
    return this.checkoutFormGroup.get('customer.phoneNo')}

  get addressStreet() { return this.checkoutFormGroup.get('address.street');}
  get addressCity() { return this.checkoutFormGroup.get('address.city');}
  get addressState() { return this.checkoutFormGroup.get('address.state');}
  get addressHouseNo() { return this.checkoutFormGroup.get('address.houseNo');}
  get addressZipCode() { return this.checkoutFormGroup.get('address.zipCode');}

  onSubmit(){
    let order = new Order(this.totalQuantity, this.totalPrice);

    const cartItems = this.cartService.cartItems;

    let orderItems: Orderitems[] = cartItems.map(tempCartItem => new Orderitems(tempCartItem.imageUrl!, tempCartItem.unitPrice!, tempCartItem.quantity!, tempCartItem.id!));

    // setup purchase order
    let purchase =new Purchaseorder();

     // set customer data to purchase order
    purchase.customer = this.checkoutFormGroup.controls['customer'].value;

    // set address data to purchase order
    purchase.address = this.checkoutFormGroup.controls['address'].value;
    
    // set order data to purchase order
    purchase.order = order;

    // set orderitems
    purchase.orderItems = orderItems;

    //make backend api call
    this.checkoutService.placeOrder(purchase).subscribe(response =>{
      const responseData = response.data;
       console.log("component response " +JSON.stringify(response));
      this.razorpayOrderId = responseData.razorpayOrderId;
       this.paymentService.processPayment(responseData.razorpayOrderId, this.totalPrice);
       this.cartService.clearCart();
       this.router.navigateByUrl('/order-confirmation');
    })
  }

  reviewCartDetails() {
    // Subscribe to cartService.totalQuantity
    this.cartService.totalQuantity.subscribe(data => this.totalQuantity = data);
    // Subscribe to cartService.totalPrice
    this.cartService.totalPrice.subscribe(data => this.totalPrice = data);
  }

}
