import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root',
})
export class Product {

  url='http://localhost:8081/products';

  constructor(private http:HttpClient){}

  getProducts(){
    return this.http.get<any[]>(this.url);
  }
}


