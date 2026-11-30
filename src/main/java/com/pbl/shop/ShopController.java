package com.pbl.shop;
import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/api")
public class ShopController {
 private final List<Product> products=new ArrayList<>();
 private final Map<Integer,CartItem> cart=new HashMap<>();
 public ShopController(){
 products.add(new Product(101,"Studio Headphones","Audio","Immersive sound for your everyday.",2499,"https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=900","BESTSELLER"));
 products.add(new Product(102,"Minimal Watch","Accessories","A clean everyday design.",3199,"https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=900","NEW"));
 products.add(new Product(103,"Everyday Backpack","Accessories","A versatile carry-all.",1899,"https://images.unsplash.com/photo-1553062407-98eeb64c6a62?w=900","POPULAR"));
 products.add(new Product(104,"Wireless Speaker","Audio","Compact sound, beautifully simple.",2799,"https://images.unsplash.com/photo-1608043152269-423dbba4e7e1?w=900","FEATURED"));
 products.add(new Product(105,"Running Sneakers","Footwear","Lightweight everyday comfort.",3599,"https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=900","TRENDING"));
 products.add(new Product(106,"Desk Lamp","Home","Warm light for your workspace.",1499,"https://images.unsplash.com/photo-1507473885765-e6ed057f782c?w=900","ESSENTIAL"));
 }
 @GetMapping("/products") public List<Product> products(){return products;}
 @GetMapping("/cart") public Map<String,Object> getCart(){return summary();}
 @PostMapping("/cart") public Map<String,Object> add(@RequestBody Map<String,Integer>b){
 int id=b.getOrDefault("productId",0),q=Math.max(1,b.getOrDefault("quantity",1));
 Product p=products.stream().filter(x->x.id()==id).findFirst().orElseThrow();
 cart.compute(id,(k,v)->{if(v==null)return new CartItem(p,q);v.setQuantity(v.getQuantity()+q);return v;});return summary();}
 @PutMapping("/cart/{id}") public Map<String,Object> update(@PathVariable int id,@RequestBody Map<String,Integer>b){
 int q=b.getOrDefault("quantity",1);if(q<=0)cart.remove(id);else if(cart.containsKey(id))cart.get(id).setQuantity(q);return summary();}
 @DeleteMapping("/cart/{id}") public Map<String,Object> remove(@PathVariable int id){cart.remove(id);return summary();}
 @PostMapping("/checkout") public Map<String,Object> checkout(){double total=cart.values().stream().mapToDouble(CartItem::getSubtotal).sum();int count=cart.values().stream().mapToInt(CartItem::getQuantity).sum();cart.clear();return Map.of("message","Demo order placed successfully!","total",total,"items",count);}
 private Map<String,Object> summary(){List<CartItem> items=new ArrayList<>(cart.values());return Map.of("items",items,"total",items.stream().mapToDouble(CartItem::getSubtotal).sum(),"count",items.stream().mapToInt(CartItem::getQuantity).sum());}
}