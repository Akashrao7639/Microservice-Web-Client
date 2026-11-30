package com.ex.Controller;

import com.ex.Entity.Product;
import com.ex.Service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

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

}

