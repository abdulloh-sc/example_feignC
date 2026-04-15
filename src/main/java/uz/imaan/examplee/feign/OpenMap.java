package uz.imaan.examplee.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "external-user-client", url = "http://router.project-osrm.org/")
public interface OpenMap {

    @GetMapping("/route/v1/driving/69.2401,41.2995;69.2797,41.3111?overview=false")
    String getDestination();
}
