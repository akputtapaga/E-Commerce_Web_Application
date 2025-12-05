import { Component, OnInit } from '@angular/core';
import { ProductService } from '../../services/product.service';
import { Product } from '../../dto/product';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, RouterModule} from '@angular/router';
import { CartItem } from '../../dto/cart-item';
import { CartService } from '../../services/cart.service';

@Component({
  selector: 'app-product-list',
  imports: [CommonModule, RouterModule],
  templateUrl: './product-list.component.html',
  styleUrl: './product-list.component.css'
})
export class ProductListComponent implements OnInit {

  products: Product[] = [];
  currentCategoryId = 1;
  searchMode:boolean = false;
  constructor(private productService: ProductService, private route: ActivatedRoute, private cartService:CartService) { }

  ngOnInit(): void {
    this.route.paramMap.subscribe(() => {
      this.listProductsAndSearch();
    })
  }

  listProductsAndSearch(){
    this.searchMode = this.route.snapshot.paramMap.has("keyword");
    if(this.searchMode){
      this.handleSearchProducts();
    }else{
      this.handleListProducts();
    }

  }

  handleListProducts() {
    const hasCategoryId = this.route.snapshot.paramMap.has("id");
    if (hasCategoryId) {
      this.currentCategoryId = +this.route.snapshot.paramMap.get("id")!;
    } else {
      this.currentCategoryId = 1;
    }
    this.productService.getProductsByCategoryId(this.currentCategoryId).subscribe(res => {
      this.products = res.data;
    })
  }
 
  handleSearchProducts(){
    const theKeyword = this.route.snapshot.paramMap.get("keyword")!;
    this.productService.searchProducts(theKeyword).subscribe(res =>{
      this.products = res.data;
    })
  }
  addToCart(theProduct:Product){
    console.log(`Adding to cart ${theProduct.name}, ${theProduct.unitPrice}`);
    const theCartItem =  new CartItem(theProduct);
    this.cartService.addToCart(theCartItem);
  }

}

