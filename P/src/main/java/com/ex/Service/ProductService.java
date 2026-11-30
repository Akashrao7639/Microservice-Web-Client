package com.ex.Service;

import com.ex.Entity.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    List<Product> productList=new ArrayList<>();

    public ProductService(){

        productList.add(new Product(1121,"laptop",34000));
        productList.add(new Product(1122,"mobile",10000));
        productList.add(new Product(1123,"monitor",6500));
        productList.add(new Product(1124,"key bord",300));
        productList.add(new Product(1125,"mouse",250));


    }

    public Product getById(int productId){

     return    productList.stream()
                .filter(product -> product.getProductId()==productId)
                .findFirst()
                .orElse(null);
    }

    public  List<Product> getAllProducts(){

        return productList;
    }
}
