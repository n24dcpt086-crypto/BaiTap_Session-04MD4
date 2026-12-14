package com.example.orderserver;

import com.netflix.discovery.DiscoveryClient;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {
    private final DiscoveryClient discoveryClient;
    private final RestClient restClient = RestClient.create();

    public OrderController(DiscoveryClient discoveryClient) {
        this.discoveryClient = discoveryClient;
    }

    @GetMapping("/getProduct/{productId}")
    public Product getProduct(@PathVariable Long productId) {
        List<ServiceInstance> instances = discoveryClient.getInstances("PRODUCT-SERVICE");

        if (instances.isEmpty()) {
            throw new ServiceUnavailableException("Không tìm thấy PRODUCT-SERVICE");
        }

        String url = instances.get(0).getUri() + "/api/v1/products/" + productId;

        try {
            return restClient.get().uri(url).retrieve().body(Product.class);
        } catch (HttpClientErrorException.NotFound e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        } catch (RestClientException e) {
            throw new ServiceUnavailableException("Không gọi được PRODUCT-SERVICE");
        }
    }
}
