import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { AppConstants } from '../../app.constants';

@Injectable({
  providedIn: 'root'
})
export class ProductService {
  constructor(private http:HttpClient){}

  getProductByProductId(theProductId:number):Observable<any>{
    return this.http.get<any>(`${AppConstants.PRODUCT_ENDPOINT}/${theProductId}`);
  }

  getProductsByCategoryId(theCategoryId:number):Observable<any>{
    return this.http.get<any>(`${AppConstants.PRODUCTS_ENDPOINT}/${theCategoryId}`);
  }

  getAllCategories():Observable<any>{
    return this.http.get<any>(`${AppConstants.CATEGORY_ENDPOINT}`);
  }

  searchProducts(theKeyword:string):Observable<any>{
    return this.http.get<any>(`${AppConstants.SEARCH_PRODUCT_ENDPOINT}/${theKeyword}`);
  }
}