import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { Product } from '../product';

@Component({
  selector: 'app-products',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './products.html',
  styleUrls: ['./products.css'],
})
export class Products {
  products:any[] = [];

  constructor(private ps:Product){}

  ngOnInit(){
    this.ps.getProducts()
      .subscribe(res => this.products = res);
  }


}
