package com.ex.Controller;

import com.ex.Entity.Product;
import com.ex.Service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/product")
@ResponseBody
public class ProductController {

    private final   ProductService productService;

    public ProductController(ProductService productService){

        this.productService=productService;
    }

    @GetMapping("/{id}")
    public Product getById(@PathVariable("id") int productId){

      return   productService.getById(productId);
    }

    @GetMapping
    public List<Product> getAllProducts(){


      return   productService.getAllProducts();
    }

    @PostMapping
    public Product saveProduct(@RequestBody Product product){

       return productService.saveProduct(product);
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable("id") int productId, @RequestBody Product newResource){


        return productService.update(productId,newResource);
    }


    @DeleteMapping("/{id}")
    public String delete( @PathVariable("id") int productId){

        return productService.delete(productId);
    }


    @PatchMapping("/{id}")
    public Product patchUpdate( @PathVariable("id") int productId, @RequestBody Map<String,Object> newResource){

      return    productService.patchUpdate(productId,newResource);
    }










}

