package uz.imaan.examplee.service;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import uz.imaan.examplee.feign.OpenMap;

@Service
@RequiredArgsConstructor
public class DestinationService {

    private final OpenMap openMap;
    @PostConstruct
    void test(){
        String destination = openMap.getDestination();
        System.err.println(destination);
    }
}
