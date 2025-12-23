package com.example.order.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

//@FeignClient(name = "식별이름", url = "${delivery.url}" ) //유레카를 쓰지 않는 경우 (url = 요청주소)
@FeignClient(name = "DELIVERY" ) //유레카를 쓰는 경우 (name = 유레카 서비스명)
public interface DeliveryFeignService {

    //main에 @EnableFeignClients 활성화
    //호출할 api서비스와 동일하게 선언함
    @PostMapping("/api/delivery")
    public void deliver(@RequestParam("orderId") String orderId,
                        @RequestParam("address") String address);

}