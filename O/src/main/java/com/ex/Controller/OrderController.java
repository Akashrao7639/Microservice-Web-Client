package com.ex.Controller;

import com.ex.DTO.OrderResponse;
import com.ex.DTO.ProductDTO;
import com.ex.ResponseSummary.CartItemSummary;
import com.ex.Service.OrderService;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;

@Controller
@ResponseBody
@RequestMapping("/order")
public class OrderController {


    private final OrderService orderService;

    public OrderController(OrderService orderService){

        this.orderService=orderService;
    }

    @GetMapping
    public Mono<OrderResponse> createOrder(@RequestParam Integer productId, @RequestParam Integer quantity) {

       return     orderService.createOrder(productId,quantity);
    }




    @GetMapping("/cartItems")
    public CartItemSummary getCartItem(){

        return orderService.getCartItem();
    }


    @GetMapping("/All")
    public List<ProductDTO> getAllProduct(){

        return  orderService.getAllProduct();
    }




    @PostMapping
    public ProductDTO saveProduct(@RequestBody ProductDTO productDTO){

        return orderService.saveProduct(productDTO);
    }


    @PutMapping
    public ProductDTO updateProduct(@PathVariable int productId,@RequestBody ProductDTO newResource){

                return orderService.updateProduct(productId,newResource);
    }


    @PatchMapping("/{id}")
    public ProductDTO patchUpdate(@PathVariable("id") int productId, @RequestBody Map<String,Object> newResource){

        return orderService.patchUpdate(productId,newResource);
    }


    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable("id") int productId){

        return  orderService.deleteProduct(productId);
    }



}

