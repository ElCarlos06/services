package org.example.services.modules.test;

import org.example.services.kernel.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.ResponseCache;

@RestController
@RequestMapping("/api-tiendita/test")
public class TestController {

    @GetMapping("")
    public ResponseEntity<ApiResponse> testApi(){

        ApiResponse response = new ApiResponse("api En funcionamiento...", HttpStatus.OK);
        return new ResponseEntity<>(response, response.getStatus());
    }

}
