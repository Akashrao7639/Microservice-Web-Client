package com.ex.Service;

import com.ex.DTO.OrderResponse;
import com.ex.DTO.ProductDTO;
import com.ex.ResponseSummary.CartItemSummary;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class OrderService {


    private final WebClient webClient;

    private List<OrderResponse> cartItems=new ArrayList<>();

    public OrderService(WebClient webClient){

        this.webClient=webClient;
    }

    public  Mono<OrderResponse> createOrder(Integer productId , Integer quantity){

   Mono<ProductDTO> productMono= webClient
                .get()
                .uri("/product/{id}",productId)
                .retrieve()
                .bodyToMono(ProductDTO.class);

     return   productMono
                 .map(productDTO -> {

                     OrderResponse response=new OrderResponse();
                     response.setOrderId(1001);
                     response.setProductName(productDTO.getProductName());
                     response.setPrice(productDTO.getPrice());
                     response.setQuantity(quantity);
                     response.setTotalAmount(productDTO.getPrice()*quantity);

                     cartItems.add(response);
                     return response;
                 });



    }

    public CartItemSummary getCartItem(){

        CartItemSummary cartItemSummary=new CartItemSummary();

        if(! cartItems.isEmpty()) {
            cartItemSummary.setOrderId(cartItems.getFirst().getOrderId());
            cartItemSummary.setCartItem(cartItems);
            double totalAmount = cartItems
                    .stream()
                    .map(OrderResponse::getTotalAmount)
                    .mapToDouble(price -> price)
                    .sum();
            cartItemSummary.setTotalAmount(totalAmount);

        }

            return cartItemSummary;

    }

    public List<ProductDTO> getAllProduct(){

       return   webClient.get()
                .uri("/product")
                .retrieve()
                .bodyToFlux(ProductDTO.class)
                .collectList()
                .block();




    }


    public ProductDTO saveProduct(ProductDTO productDTO){


       return webClient.post()
                .uri("/product")
                .bodyValue(productDTO)
                .retrieve()
                .bodyToMono(ProductDTO.class)
                .block();
    }


    public ProductDTO updateProduct(int productId,ProductDTO newResource){

       return   webClient.put()
                 .uri("/product/{id}",productId)
                 .bodyValue(newResource)
                 .retrieve()
                 .bodyToMono(ProductDTO.class)
                 .block();

    }


    public ProductDTO patchUpdate(int productId, Map<String ,Object> newResource){


        return    webClient.patch()
                   .uri("/product/{id}",productId)
                   .bodyValue(newResource)
                   .retrieve()
                   .bodyToMono(ProductDTO.class)
                   .block();
    }


    public String deleteProduct(int productId){


          return webClient.delete()
                  .uri("/product/{id}",productId)
                  .retrieve()
                  .bodyToMono(String.class)
                  .block();


    }

}
