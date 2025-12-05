import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, RouterModule } from '@angular/router';
import { ProductService } from '../../services/product.service';
import { CommonModule } from '@angular/common';
import { Product } from '../../dto/product';
import { CartItem } from '../../dto/cart-item';
import { CartService } from '../../services/cart.service';

@Component({
  selector: 'app-master-display',
  imports: [RouterModule,CommonModule],
  templateUrl: './master-display.component.html',
  styleUrl: './master-display.component.css'
})
export class MasterDisplayComponent implements OnInit{

  products:Product[]= [];
  constructor(private productService:ProductService,private route:ActivatedRoute, private cartService:CartService){}

  ngOnInit(): void {
    this.getProductById();
  }
 getProductById(){
   const theProductId = +this.route.snapshot.paramMap.get('id')!;
   console.log("Product Id: "+theProductId);
   this.productService.getProductByProductId(theProductId).subscribe(res => {
    this.products = [res.data];
   })
 }

  addToCart(theProduct:Product){
     console.log(`Adding to cart ${theProduct.name}, ${theProduct.unitPrice}`);
     const theCartItem =  new CartItem(theProduct);
     this.cartService.addToCart(theCartItem);
   }

}
