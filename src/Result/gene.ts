import {Component,OnInit}from"@angular/core";
import {,CommonModule}from"@angular/common";
import {,ActivatedRoute}from"@angular/router";
@Component({ 
selector: " app-product-detail " , 
imports:[CommonModule,], 
template:` 
<div class="container" >
	<div class="product-detail" *ngIf="product" [routerLink]="['/product', product.id]" >
		<h2 >{{product.name}}
		</h2>
		<p class="price" >{{product.price}}
		</p>
		<p class="description" >{{product.name}}
		</p>
	</div>
</div>
` ,, 
styleUrls:["./product-detail.component.css",]}
 )
export class ProductDetailComponent implements  OnInit 
{
constructor(private route:ActivatedRoute)
{
null}
ngOnInit(){
const productId=Number(this.route.snapshot.paramMap.get("id"));
this.product=this.getProductById(productId);
}
getProductById(id:number,){
const products=[{id:1 , name:"Apple" , price:11 , image:"./1.png" , } , 
{id:2 , name:"Banana" , price:15 , image:"./2.png" , } , 
{id:3 , name:"Orange" , price:20 , image:"./3.png" , } , 
{id:4 , name:"Tomato" , price:5 , image:"./4.png" , } , 
]null;
null
return products.find(product => product.id===id);}
}