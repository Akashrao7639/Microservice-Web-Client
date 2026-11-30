package com.ex.Service;

import com.ex.DTO.OrderResponse;
import com.ex.DTO.ProductDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class OrderService {


    private final WebClient webClient;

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

                     return response;
                 });



    }

}
